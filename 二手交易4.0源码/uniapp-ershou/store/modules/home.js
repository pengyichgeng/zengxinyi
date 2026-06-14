export default {
	namespaced: true,
	state: () => ({
		publishPanel: false,
		allow_ani: false,
		timeout: null
	}),
	mutations: {
		setPublishPanel(state, value) {
			state.publishPanel = value;
		},
		setAllow_ani(state, value) {
			state.allow_ani = value;
		}
	},
	actions: {
		evalStop(context) {
			clearInterval(context.timeout)
			context.timeout = null
			context.timeout = setTimeout(() => {
				context.commit('setAllow_ani', false)
			}, 500);
		}
	}
}

