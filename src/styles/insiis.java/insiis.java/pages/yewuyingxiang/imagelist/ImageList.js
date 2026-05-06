function getImanListByOpseno(opseno,aaa121){
	getImanList1(opseno,aaa121,getImanListSuccess,doFail);
}

function getImanListSuccess(response){
	var imgLst = response.data;
	var gridItemStore = Ext.getCmp("grid1").store;
	var gridItemData = new Array();
	for (var i = 0; i < imgLst.length; i++) { // 显示待遇项目列表
		gridItemData[i] = new Ext.data.Record({});
		gridItemData[i].data.eaz280 = imgLst[i].eaz280;
		gridItemData[i].data.eaz281 = imgLst[i].eaz281;
		gridItemData[i].data.eaz421 = imgLst[i].eaz421;
		gridItemData[i].data.eaz348 = imgLst[i].eaz348;
		gridItemData[i].data.eaz347 = imgLst[i].eaz347;
		gridItemData[i].data.eaz290 = imgLst[i].eaz290;
		gridItemData[i].data.eaz340 = imgLst[i].eaz340;
	}
	gridItemStore.removeAll();
	gridItemStore.add(gridItemData);
}

function doFail(response) {
	odin.showErrorMessage(response);
	//odin.reset();
}

function showimage(){
	var imagegrid = odin.ext.getCmp('grid1');
	var imagestore = imagegrid.store;
	var imgObj ="";
	var n = 0;
	 if(imagestore.getCount()>0){
		for(i=0;i<imagestore.getCount();i++){
			var rs = imagestore.getAt(i);
			if(rs.get('check')==true){
				imgObj +=  rs.get('eaz348') + rs.get('eaz347')+"|";
				n++;
			}
		}
		if(n>0){
			imgObj = imgObj.substring(0,imgObj.length-1);
			showImage(imgObj);
		}else{
			alert("请先选择需要预览的影像");
			return;
		}
	}
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	var imgObj = ds.itemAt(rowIndex).get("eaz348")+ds.itemAt(rowIndex).get("eaz347");
	 
	showImage(imgObj);
}

function showImage(imgObj){
	
	 
	
	openScanner(1);
	 
	ShowNetworkImages(imgObj);
}

function add(){
	upload();
}

function del(){
	var imagegrid = odin.ext.getCmp('grid1');
	var imagestore = imagegrid.store;
	var imgObj ="";
	var n = 0;
	 if(imagestore.getCount()>0){
		for(i=0;i<imagestore.getCount();i++){
			var rs = imagestore.getAt(i);
			if(rs.get('check')==true){
				imgObj +=  rs.get('eaz340') +",";
				n++;
			}
		}
		if(n>0){
			imageDel(imgObj,imageDelSuccess,doFail);
		}else{
			alert("请先选择需要删除的影像");
			return;
		}
	}
}

function imageDelSuccess(response){
	alert("删除成功");
	getImanListByOpseno(document.all.opseno.value,document.all.aaa121.value);
}

function openimage(){
	try{
		openScanner();
	}catch(e){
		alert(e);
	}
}

function upload(){
	try{
		var url = document.all.imanaddress.value+'CosImageUploadServlet';//影像上传响应url
		var param = document.all.acceptno.value;//受理号

		UploadFile(url,param,'listen()');//回调listen()
	}catch(e){
		alert(e);
		return;
	}
}

function listen(){
	alert("上传成功");
	getImanListByOpseno(document.all.opseno.value,document.all.aaa121.value);
}

function getImanNo(){
	   var businessType = document.all.aaa121.value;
	   getImanAcceptNo(businessType,getImanNoSuccess,doFail);
}

function getImanNoSuccess(response){
	   //document.all.imanaddress.value = response.data.return_ImanSYSADD;
}

