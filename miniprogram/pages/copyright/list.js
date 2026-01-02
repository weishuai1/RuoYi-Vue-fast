const { request, getToken, setToken } = require("../../utils/request");

Page({
  data: {
    keyword: "",
    list: [],
    total: 0,
    pageNum: 1,
    pageSize: 10,
    loading: false,
    finished: false
  },

  onLoad() {
    if (!getToken()) {
      wx.reLaunch({ url: "/pages/login/login" });
      return;
    }
    this.fetchList(true);
  },

  onReachBottom() {
    if (this.data.loading || this.data.finished) return;
    this.fetchList(false);
  },

  onPullDownRefresh() {
    this.fetchList(true).finally(() => wx.stopPullDownRefresh());
  },

  onKeywordInput(e) {
    this.setData({ keyword: e.detail.value });
  },

  onSearch() {
    this.fetchList(true);
  },

  goMine() {
    wx.navigateTo({ url: "/pages/copyright/mine" });
  },

  goLogin() {
    setToken("");
    wx.reLaunch({ url: "/pages/login/login" });
  },

  goDetail(e) {
    const id = e.currentTarget.dataset.id;
    wx.navigateTo({ url: `/pages/copyright/detail?id=${id}` });
  },

  async fetchList(reset) {
    if (this.data.loading) return;
    this.setData({ loading: true });
    try {
      const pageNum = reset ? 1 : this.data.pageNum + 1;
      const res = await request({
        url: "/app/copyright/list",
        data: {
          keyword: this.data.keyword,
          pageNum,
          pageSize: this.data.pageSize
        }
      });
      if (!res || res.code !== 200) {
        wx.showToast({ title: res?.msg || "º”‘ÿ ß∞‹", icon: "none" });
        return;
      }
      const rows = res.rows || [];
      const merged = reset ? rows : this.data.list.concat(rows);
      const total = res.total || 0;
      this.setData({
        list: merged,
        total,
        pageNum,
        finished: merged.length >= total
      });
    } catch (e) {
      wx.showToast({ title: e.message || "º”‘ÿ ß∞‹", icon: "none" });
    } finally {
      this.setData({ loading: false });
    }
  }
});

