export default {
	namespaced: true,
	state: () => ({
		list: [{
			url: '/pages/index/index'
		}, {
			url: '/pages/dynamic/dynamic'
		}, {
			url: '/pages/message/message'
		}, {
			url: '/pages/mine/mine'
		}],
		current: 0,
		height: 0
	}),
	mutations: {
		setCurrent(state, payload) {
			state.current = payload
		},
		setHeight(state, payload) {
			state.height = payload
		}
	}
}