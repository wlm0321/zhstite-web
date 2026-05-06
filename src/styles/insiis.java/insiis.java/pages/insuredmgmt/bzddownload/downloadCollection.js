
// 定义下载数量
var downloadCount = 0;

/**
 * 搜索条选择的时候调用的方法
 */
function doSelect(response){
	// 获取人员基本信息
	document.all.aac001.value = response.aac001;
	document.all.aae135.value = response.aae135;
	document.all.aac003.value = response.aac003;
	odin.setSelectValue('aaa029',response.aaa029);
	odin.setSelectValue('aac004',response.aac004);	
	odin.setSelectValue('aac005',response.aac005);
	odin.setSelectValue('aac012',response.aac012);	
	// 加载本地系统缴费信息
	queryLocal();	
}

function doReset(){
	odin.reset();
}

/*面板切换直接查询数据*/
function beforeTabChange(tabPanel,newTab,currentTab){    	
    if(newTab.getId()=="tab2"){
   		// 如果下载的缴费记录为空，则执行查询。
    	//if(downloadCount == 0){
    	//	queryRomote();
    	//}		
    }
}

// 刷新下载缴费记录
function query(){
	queryRomote();		
}	

function queryRomote(){
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		odin.alert("请先查询需要下载缴费的信息人员");
		return;
	}
	getDy0010RetList(aac001,getDy0010RetListSucc,fail);
}

function queryLocal(){
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		odin.alert("请先查询需要下载缴费的信息人员");
		return;
	}
	// 调用查询方法
	getAc43List(aac001,queryLocalSucc,fail);
}  

/*显示下载成功的数据*/	
function queryLocalSucc(response){
	var benefitListStore = Ext.getCmp("grid1").store;
   	var rs = new Array(response.data.ac43items.length);
   	if(response.data.ac43items.length == 0){
   		odin.alert("如果已经操作下载业务，请等待远程服务器下载缴费数据。");
   		return ;
   	}
 	for(i=0; i<response.data.ac43items.length; i++){
   		rs[i] = new Ext.data.Record(response.data.ac43items[i]);
   	}
	benefitListStore.removeAll();
 	benefitListStore.add(rs);
}

function download(){
	var aac001 = document.all.aac001.value;
	if(aac001 == null || aac001 == ""){
		odin.alert("请先查询需要下载缴费的信息人员");
		return;
	}
	saveDy0010ByAac001(aac001,downloadSucc,fail);
}

function downloadSucc(){
	odin.alert("提交下载任务成功，请等待服务下载缴费信息！");
}


// 请求失败 
function fail(response){
	odin.showErrorMessage(response);
}
    
    
function getDy0010RetListSucc(response){
	// 获取下载缴费记录数
	downloadCount = response.data.ac43items.length;
	var benefitListStore = Ext.getCmp("grid2").store;
   	var rs = new Array(downloadCount);
   	if(downloadCount == 0){
   		odin.alert("如果已经执行下载业务，请等待远程服务器下载缴费数据。");
   		return ;
   	}
 	for(i=0; i<response.data.ac43items.length; i++){
   		rs[i] = new Ext.data.Record(response.data.ac43items[i]);
   	}
	benefitListStore.removeAll();
 	benefitListStore.add(rs);
}
    
// 保存        
function save(){
	odin.submit(document.DownloadCollectionFormId, saveSucc, fail);
}

function saveSucc(){
	odin.alert("保存缴费记录成功");
	doReset();
}

    
    
    
 
    

