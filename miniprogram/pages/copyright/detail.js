const { request, getToken } = require("../../utils/request");

Page({
  data: {
    id: null,
    item: null
  },

  onLoad(options) {
    if (!getToken()) {
      wx.reLaunch({ url: "/pages/login/login" });
      return;
    }
    const id = options.id ? Number(options.id) : null;
    this.setData({ id });
    if (id) this.fetchDetail(id);
  },

  async fetchDetail(id) {
    try {
      const res = await request({ url: `/app/copyright/${id}` });
      if (!res || res.code !== 200) {
        wx.showToast({ title: res?.msg || "º”‘ÿ ß∞‹", icon: "none" });
        return;
      }
      this.setData({ item: res.data || null });
    } catch (e) {
      wx.showToast({ title: e.message || "º”‘ÿ ß∞‹", icon: "none" });
    }
  }
});

