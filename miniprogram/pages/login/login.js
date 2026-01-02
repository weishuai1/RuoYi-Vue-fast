const { request, setToken } = require("../../utils/request");

Page({
  data: {
    username: "admin",
    password: "admin123",
    code: "",
    uuid: "",
    captchaImg: "",
    loading: false
  },

  onLoad() {
    this.refreshCaptcha();
  },

  onUsernameInput(e) {
    this.setData({ username: e.detail.value });
  },

  onPasswordInput(e) {
    this.setData({ password: e.detail.value });
  },

  onCodeInput(e) {
    this.setData({ code: e.detail.value });
  },

  async refreshCaptcha() {
    try {
      const res = await request({ url: "/captchaImage" });
      if (!res || res.code !== 200) {
        wx.showToast({ title: res?.msg || "»ñÈ¡ÑéÖ¤ÂëÊ§°Ü", icon: "none" });
        return;
      }
      if (res.captchaEnabled === false) {
        this.setData({ uuid: "", captchaImg: "", code: "" });
        return;
      }
      const img = res.img ? `data:image/jpg;base64,${res.img}` : "";
      this.setData({ uuid: res.uuid || "", captchaImg: img, code: "" });
    } catch (e) {
      wx.showToast({ title: "»ñÈ¡ÑéÖ¤ÂëÊ§°Ü", icon: "none" });
    }
  },

  async onLogin() {
    if (this.data.loading) return;
    this.setData({ loading: true });
    try {
      const payload = {
        username: this.data.username,
        password: this.data.password,
        code: this.data.code,
        uuid: this.data.uuid
      };
      const res = await request({ url: "/login", method: "POST", data: payload });
      if (!res || res.code !== 200) {
        wx.showToast({ title: res?.msg || "µÇÂ¼Ê§°Ü", icon: "none" });
        await this.refreshCaptcha();
        return;
      }
      setToken(res.token || "");
      wx.reLaunch({ url: "/pages/copyright/list" });
    } catch (e) {
      wx.showToast({ title: e.message || "µÇÂ¼Ê§°Ü", icon: "none" });
      await this.refreshCaptcha();
    } finally {
      this.setData({ loading: false });
    }
  }
});

