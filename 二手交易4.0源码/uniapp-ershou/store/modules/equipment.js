export default {
  namespaced: true,
  state: () => ({
    statusBarHeight: 0
  }),
  mutations: {
    setEQStatusBarHeight(state, payload) {
      state.statusBarHeight = payload
    }
  }
}