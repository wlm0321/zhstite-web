var tree;
/**
 * 加载功能树
 */
var timeObj = null;
var olddate = null;
function onLoad(){
	olddate = new Date();
	//odin.ext.get(document.body).mask(odin.msg, odin.msgCls);
    tree = new dhtmlXTreeObject("treeBox", "100%", "100%", 0);
	tree.setImagePath(contextPath+"/basejs/tree/imgs/csh_bluebooks/");
    tree.enableCheckBoxes(1);

	//tree.enableThreeStateCheckboxes(true);
	tree.loadXML(contextPath + "/sys/userAction.do?method=getAreaXmlInfo&userid=" +
	parent.editUserId);

	//timeObj = window.setInterval("testIsLoadComplete()",50);
}
function testIsLoadComplete(){
	if(tree.getItemText('330400')!=""){
		odin.ext.get(document.body).unmask();
		if(timeObj!=null){
			window.clearInterval(timeObj);
			timeObj = null;
		}
		//alert(new Date().getElapsed(olddate));
	}
}

/**
 * 选择好功能后的一个授权提交
 */
function submit(){
	
	var fm =  document.areaForm;
	fm.method.value = "saveAreas";
	var list=tree.getAllCheckedBranches();//获取所有选中和处于半选状态的id
	var ids;
	if (list.substr(list.length-1,1)==',')
		ids = list.substr(0,list.length-1);
	else
		ids = list;
	fm.areaids.value = ids;
	
	fm.userid.value = parent.editUserId;
	//alert(ids);
	parent.odin.ext.getCmp('areaWin').hide();
	odin.submit(fm,saveSuccess,saveSuccess);
}
/**
 * 保存成功提示
 * @param {Object} response
 */
function saveSuccess(response){
	parent.odin.alert(response.mainMessage);
}


