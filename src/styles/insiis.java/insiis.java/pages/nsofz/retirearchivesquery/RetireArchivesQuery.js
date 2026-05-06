

function retriveInfo(response){
		var aac001=response.aac001;	   
		document.all.aac001.value=aac001;
		if(aac001!=""){ 
			retrieveArchives(aac001,retrieveArchivesSucc,doFail);
		}
} 	

function retrieveArchivesSucc(response){
	if(response.data){
		hisPayInfoLst=response.data.hisPayInfoLst;
   		document.all.eab001.value=response.data.eab001;
   		eab001Change();
		odin.setSelectValue("aae140",response.data.aae140); 
		odin.setSelectValue("aic161",response.data.aic161);
		if(response.data.aaa154==null ||response.data.aaa154==""){
			odin.setSelectValue("aaa154","000");
		}else{
			odin.setSelectValue("aaa154",response.data.aaa154);
		}
		if(response.data.aaa152==null ||response.data.aaa152==""){
			odin.setSelectValue("aaa152","00");
		}else{
			odin.setSelectValue("aaa152",response.data.aaa152);
		}
		if(response.data.aac019==null ||response.data.aac019==""){
			odin.setSelectValue("aac019","0");
		}else{
			odin.setSelectValue("aac019",response.data.aac019);
		}	
		
		document.all.aae200y.value = parseInt(parseInt(response.data.aae200)/12);
		document.all.aae200m.value = parseInt(response.data.aae200)%12;
		
		document.all.aae201y.value = parseInt(parseInt(response.data.aae201)/12);
		document.all.aae201m.value = parseInt(response.data.aae201)%12;
		
		document.all.aae203y.value = parseInt(parseInt(response.data.aae203)/12);
		document.all.aae203m.value = parseInt(response.data.aae203)%12;
		
		document.all.aae204y.value = parseInt(parseInt(response.data.aae204)/12);
		document.all.aae204m.value = parseInt(response.data.aae204)%12;
		
		//document.all.aae204.value=response.data.aae204;
		//document.all.aae203.value=response.data.aae203;
		if(!(response.data.aac021==null|| response.data.aac021=="")){
			document.all.aac021.value=odin.Ajax.formatDate(response.data.aac021);
		} 
		//document.all.aae200.value=response.data.aae200;
		if(!(response.data.aic162==null||response.data.aic162=="")){
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
		}
		document.all.eae007.value=response.data.eae007;
		//document.all.aae201.value=response.data.aae201;
		document.all.aic164.value=response.data.aic164;
		document.all.aic165.value=response.data.aic165;
		document.all.eic009.value=response.data.eic009;
		document.all.ekc002.value=response.data.ekc002;
		document.all.ekc008.value=response.data.ekc008;
		document.all.aae010.value=response.data.aae010;
		document.all.eac014.value=response.data.eac014;
		document.all.eac016.value=response.data.eac016;
		document.all.eac015.value=response.data.eac015;
		document.all.aae013.value=response.data.aae013; 
		document.all.eaz049.value=response.data.eaz049;
		document.all.aae009.value=response.data.aae009;
		//document.all.aae005.value=response.data.aae005;
		//document.all.eac101.value=response.data.eac101;
		//document.all.aae006.value=response.data.aae006;
		odin.setSelectValue("aae140",response.data.aae140);
		odin.setSelectValue("aae116",response.data.aae116);
		odin.setSelectValue("eac048",response.data.eac048);
		odin.setSelectValue("aae008",response.data.aae008);
		odin.setSelectValue("aae145",response.data.aae145);
		odin.setSelectValue("eae035",response.data.eae035);
		odin.setSelectValue("eae028",response.data.eae028);
		oldLst=response.data.oldLst;
	  	/*var gridItemStore=Ext.getCmp("gridItem").store;
  		var gridItemData=new Array(); 		
  		for(var i=0;i<oldLst.length;i++){	//显示待遇项目列表
  			gridItemData[i]=new Ext.data.Record({});
  			gridItemData[i].data.aaa036=oldLst[i].aaa036;
  			gridItemData[i].data.aaa037=oldLst[i].aaa037; 
  			gridItemData[i].data.aae019=oldLst[i].aae019;
  		}
  		gridItemStore.removeAll();
  		gridItemStore.add(gridItemData); */
  	}
}

function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}

