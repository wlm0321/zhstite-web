

function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	var aac003=response.aac003;
	document.all.aac001.value=aac001;
	document.all.aac003.value=aac003;
	odin.ext.getCmp('grid1').store.removeAll();
	var nowDate=new Date();
	var abc=nowDate.format("Y-m-d");
	document.all.ake010_end.value=abc;
}

function getInfo(){
	odin.ext.getCmp('grid1').store.removeAll();
	if((document.all.aac001.value=="")&&(document.all.aaz216.value=="")){
		alert("请选择人员或结算流水号!");
		return false;
	}
	
	var aac001=document.all.aac001.value;
	var aae030=document.all.ake010_str.value;
	var aae031=document.all.ake010_end.value;
	var aaz216=document.all.aaz216.value;
	var merDTO={};
	merDTO.aac001=document.all.aac001.value;
	merDTO.ake010_str=document.all.ake010_str.value;
	merDTO.ake010_end=document.all.ake010_end.value;
	merDTO.aaz216=document.all.aaz216.value;
 	getExamInfo(merDTO,getInfoSuccess,null);
}

function getInfoSuccess(response){
	var gridStore=Ext.getCmp("grid1").store;
  	var gridData=new Array(response.data.list.length);
	for(var i=0;i<response.data.list.length;i++){	
		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.check=false;
		gridData[i].data.aaz216=(response.data.list[i])[0].aaz216;
		gridData[i].data.akc190=(response.data.list[i])[0].akc190;
		gridData[i].data.aae044=(response.data.list[i])[1].aae044;
		gridData[i].data.eac001=(response.data.list[i])[2].eac001;
		gridData[i].data.aac001=(response.data.list[i])[2].aac001;
		gridData[i].data.aac003=(response.data.list[i])[2].aac003;
		gridData[i].data.aae140=(response.data.list[i])[0].aae140;
		gridData[i].data.ake010=(response.data.list[i])[0].ake010;
	    gridData[i].data.aka077=(response.data.list[i])[0].aka077;
		gridData[i].data.aae019=(response.data.list[i])[0].aae019;
		gridData[i].data.aae011=(response.data.list[i])[0].aae011;
		gridData[i].data.aae013=(response.data.list[i])[0].aae013;
	}
	gridStore.removeAll();
	gridStore.add(gridData);
}

function save(){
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
		odin.getGridJsonData("grid1");
		if(confirm("确认退费吗?")){
        	odin.submit(document.all.ExamExpenseReturnForm,doSuccess,null);
		}
	}
}

function doSuccess(){
	alert("操作成功!");
	getInfo();
}
  	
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



