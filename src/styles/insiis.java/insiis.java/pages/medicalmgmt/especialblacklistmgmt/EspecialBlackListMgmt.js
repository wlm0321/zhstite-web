function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
}

function doAae031(obj){
	doTime(obj);
	var today = new Date();
	var a = today.format('Y-m-d');
	if(obj.value>a){
		alert("不能大于今天!");
		obj.value=a;
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	document.all.aac001.value=aac001;
	}
function getInfo(){
	if(document.all.eaz026.value=="0"){
		document.all.cx.disabled=true;
		document.all.jr.disabled=false;
	}
	if(document.all.eaz026.value=="1"){
		document.all.jr.disabled=true;
		document.all.cx.disabled=false;
	}
	if(document.all.eaz026.value==""){
		alert("请选择黑名单标志!");
		return false;
	}
	odin.ext.getCmp('grid1').store.removeAll();
	var eaz026=document.all.eaz026.value;
	var aac001=document.all.aac001.value;
	if(document.all.eaz026.value=="0"){
		if(document.all.aka120.value==""){
			alert("请输入疾病名称!");
			return false;
			}
		if(document.all.qfje.value==""){
			alert("请输入起付金额!");
			return false;
			}
		if(document.all.ake010_str.value==""){
			alert("请输入结算时间!");
			return false;
			}
	}
	var qfje=document.all.qfje.value;
	var aka120=document.all.aka120.value;
	var startDate=document.all.ake010_str.value;
	var endDate=document.all.ake010_end.value;
	var eblmqDTO={};
	eblmqDTO.eaz026=document.all.eaz026.value;
	eblmqDTO.aac001=document.all.aac001.value;
	eblmqDTO.aka120=document.all.aka120.value;
	eblmqDTO.qfje=document.all.qfje.value;
	eblmqDTO.startDate=document.all.ake010_str.value;
	eblmqDTO.endDate=document.all.ake010_end.value;
 	espQuery(eblmqDTO,getInfoSuccess,doFail);
	}
function getInfoSuccess(response){
	var gridStore=Ext.getCmp("grid1").store;
  	var gridData=new Array(response.data.espList.length); 
  	if(document.all.eaz026.value=="1"){
		for(var i=0;i<response.data.espList.length;i++){		
			gridData[i]=new Ext.data.Record({});
	  		gridData[i].data.check=false;
			gridData[i].data.eaz026=(response.data.espList[i])[0];
			if((response.data.espList[i])[1]!=null){
				gridData[i].data.eaa033=odin.Ajax.formatDate((response.data.espList[i])[1]);
				}else{
					gridData[i].data.eaa033="";
					}
			if((response.data.espList[i])[2]!=null){
				gridData[i].data.aaz308=(response.data.espList[i])[2];
				}else{
					gridData[i].data.aaz308=-1;
					}
			gridData[i].data.eac001=(response.data.espList[i])[3];
			gridData[i].data.aac003=(response.data.espList[i])[4];
			gridData[i].data.akc196="";
			gridData[i].data.ljfy="";
			gridData[i].data.jbcs="";
			gridData[i].data.bxje="";
			gridData[i].data.aac001=(response.data.espList[i])[9];
			gridData[i].data.aae013="";
		}
  	}
	else{
		for(var i=0;i<response.data.espList.length;i++){		
			gridData[i]=new Ext.data.Record({});
	  		gridData[i].data.check=false;
			gridData[i].data.eaz026="";
			gridData[i].data.eaa033="";
			gridData[i].data.aaz308=-1;
			gridData[i].data.eac001=(response.data.espList[i])[3];
			gridData[i].data.aac003=(response.data.espList[i])[4];
			gridData[i].data.akc196=(response.data.espList[i])[5];
			gridData[i].data.ljfy=(response.data.espList[i])[6];
			gridData[i].data.jbcs=(response.data.espList[i])[7];
			gridData[i].data.bxje=(response.data.espList[i])[8];
			gridData[i].data.aac001=(response.data.espList[i])[9];
			gridData[i].data.aae013="";
		}
	}		
	gridStore.removeAll();
	gridStore.add(gridData);
	}
function doFail(){
	
}
function itemQuery(grid,rowIndex,event){
		var ds=grid.store.data;
		var obj ={};
		obj.aac001=ds.itemAt(rowIndex).get("aac001");
		obj.startDate=document.all.ake010_str.value;
		obj.endDate=document.all.ake010_end.value;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/especialblacklistmgmt/EspecialBlackListMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");      
	}
	
//新增黑名单
function addBlack(){
	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  	    document.all.flag.value="1";
			odin.getGridJsonData("grid1");	 
            odin.submit(document.all.espForm,doSuccess,null);  
		   }
	}
//撤消黑名单
function cancelBlack(){
	var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  		document.all.flag.value="-1";
			odin.getGridJsonData("grid1");	 
            odin.submit(document.all.espForm,doSuccess,null);  
		   }
	} 
function doSuccess(){
  	/**var store = odin.ext.getCmp('grid1').store;
	for(var i=0;i<store.getCount();i++){
	  	if(store.data.itemAt(i).get("check")){
	 		store.remove(store.data.itemAt(i));
			}
		}*/
	alert("操作成功!");
	getInfo();
	//odin.ext.getCmp('grid1').store.removeAll();
  	}


