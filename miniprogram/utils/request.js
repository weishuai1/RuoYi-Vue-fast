const { baseUrl } = require("./config");

function getToken() {
  return wx.getStorageSync("token") || "";
}

function setToken(token) {
  wx.setStorageSync("token", token || "");
}

function request(options) {
  const token = getToken();
  const header = Object.assign(
    { "Content-Type": "application/json" },
    options.header || {},
    token ? { Authorization: `Bearer ${token}` } : {}
  );

  return new Promise((resolve, reject) => {
    wx.request({
      url: `${baseUrl}${options.url}`,
      method: options.method || "GET",
      data: options.data || {},
      header,
      success: (res) => {
        const data = res.data || {};
        // 若依：401 需要登录
        if (res.statusCode === 401) {
          reject(new Error("未登录或登录已过期"));
          return;
        }
        resolve(data);
      },
      fail: (err) => reject(err)
    });
  });
}

module.exports = { request, getToken, setToken };

