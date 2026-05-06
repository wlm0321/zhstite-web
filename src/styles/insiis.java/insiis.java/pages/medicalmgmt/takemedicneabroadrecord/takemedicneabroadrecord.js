function checkRetrieAdminAudit(response){
	var projid = document.all.projid.value;
	odin.formClear(document.all.TakemedicneabroadrecordFrom);	
	var aac001=response.aac001;
    var aac003=response.aac003;	
    document.all.aac001.value=aac001;
    document.all.aac003.value=aac003;
    document.all.eac001.value=response.eac001;
    if(projid != null && projid != "null"){
    	document.all.projid.value=projid;
    } 
    var nowDate=new Date();
	var abc=nowDate.format("Y-m-d");
    document.all.aae030.value=abc;
    
    var qemDTO = {};
    qemDTO.aac001 = aac001;
  	query(qemDTO,succfun1,null,null,null);
    
    //获取医保联系手机
	getEac101yb(aac001,getEac101ybSuccess,null);
	//获取医保其他联系电话
	getAae014yb(aac001,getaae014ybSuccess,null);
	//获取绑定手机
	getTelToAcc001(aac001,getTelToAcc001Success,null);
	//获取养老待遇联系电话
	getAae005dy(aac001,getAae005dySuccess,null);
	
    if(projid != null && projid != "null"){
    	getprojid(projid,getProjidSuccess,null);
    }
} 
function getProjidSuccess(response){
     
     var aae030=response.data[0].aae030;
	 var aae031=response.data[0].aae031;
	 var bke260=response.data[0].bke260;
	 if(aae030!=null && aae030 != ""){ 
	  document.all.aae030.value= aae030;
	 }
	 if(aae031!=null && aae031 != ""){ 
	 	document.all.aae031.value = aae031;
	 }
     if(bke260!=null && bke260 != ""){ 
	 	document.all.aae335.value = bke260;
	 }

}

function succfun1(response){
	 if((response.data.flag == "-1")){
      if(!confirm("该人员当前时间不享受医疗待遇！"+"\n"+"执行修改点 “确定”")){
      	    odin.reset();
	  } 
  
	} 
	var gridStore=Ext.getCmp("grid1").store;
	var gridData=new Array(response.data.list.length);
	for(var i=0;i<response.data.list.length;i++){	
		gridData[i]=new Ext.data.Record({});
        gridData[i].data.aaz308=(response.data.list[i][0]).aaz308;
        gridData[i].data.aac001=(response.data.list[i][0]).aac001;
        gridData[i].data.aaz267=(response.data.list[i][0]).aaz267;
	 	gridData[i].data.aae335=(response.data.list[i][1]).aae335;
	 	gridData[i].data.aae336=(response.data.list[i][1]).aae336;
	 	gridData[i].data.aae013=(response.data.list[i][1]).aae013;
	 	gridData[i].data.aae100=(response.data.list[i][0]).aae100;
	  var aae030=(response.data.list[i][0]).aae030;
	  var aae031=(response.data.list[i][0]).aae031;
	 var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	 var b="";
	 if(aae031=="0"||aae031==""){
	 	b="";
	 }else{
	  b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
		
	 }
	    gridData[i].data.aae030=a;
	   gridData[i].data.aae031=b;

	}
	gridStore.removeAll();
	gridStore.add(gridData);
}
 
function getEac101ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.eac101.value = response.data;
	}
}
function getaae014ybSuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae0142.value = response.data;
	}
}
function getTelToAcc001Success(response){
	if(response.data !=null && response.data != "" ){
		document.all.tel.value = response.data;
	}
}
function getAae005dySuccess(response){
	if(response.data !=null && response.data != "" ){
		document.all.aae005dy.value = response.data;
	}
}



function doSave(){
	document.all.flag.value='2';
	if(document.all.aac001.value==null){
     	alert("人员不能为空！");
	    return false;   
    }
    if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
       alert("开始时间不能为空!");
       return false;   
    }
  	var chrDTO={}
    var thisTime =document.all.aae031.value.replace(/-/g,"");
	chrDTO.aac001=document.all.aac001.value;
	chrDTO.aae031=thisTime;
	odin.submit(document.all.TakemedicneabroadrecordFrom,doSaveSuccess,null);	
}

function update(){
	var aaz267;	
	aaz267=document.all.aaz267.value
	if(aaz267==null||aaz267==""){
		alert("请双击需要更新的数据");
		return false;
	}
	document.all.flag.value='1';
	if(document.all.aac001.value==null){
     	alert("人员不能为空！");
	    return false;   
    }
    if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
       alert("开始时间不能为空!");
       return false;   
    }
   
  	var chrDTO={}
    var thisTime =document.all.aae031.value.replace(/-/g,"");
	chrDTO.aac001=document.all.aac001.value;
	chrDTO.aae031=thisTime;
	odin.submit(document.all.TakemedicneabroadrecordFrom,doSaveSuccess,null);	
}

function deleteinfo(){
	var aaz267;	
	aaz267=document.all.aaz267.value
	if(aaz267==null||aaz267==""){
		alert("请双击需要删除的数据");
		return false;
	}
	document.all.flag.value='3';
	if(document.all.aac001.value==null){
     	alert("人员不能为空！");
	    return false;   
    }
    if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
       alert("开始时间不能为空!");
       return false;   
    }
  	var chrDTO={}
    var thisTime =document.all.aae031.value.replace(/-/g,"");
	chrDTO.aac001=document.all.aac001.value;
	chrDTO.aae031=thisTime;
	odin.submit(document.all.TakemedicneabroadrecordFrom,doSaveSuccess,null);	
}
function doSaveSuccess(){
	alert("操作成功！");
	}
	 
function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data;
		
		 document.all.aae013.value=ds.itemAt(rowIndex).get("aae013");
		document.all.aac001.value=ds.itemAt(rowIndex).get("aac001");
		document.all.aae335.value=ds.itemAt(rowIndex).get("aae335");
	     document.all.aaz267.value=ds.itemAt(rowIndex).get("aaz267");
	   
	      document.all.aae336.value=ds.itemAt(rowIndex).get("aae336");
	      document.all.aae030.value=ds.itemAt(rowIndex).get("aae030");
 
	      document.all.aae031.value=ds.itemAt(rowIndex).get("aae031");
	      document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
	}
 function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
} 
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}
//	checktime();
}

function doAae031(obj){
 
	if(document.all.aac001.value=="null"){
		alert("请先选择人员");
		return;
	}
	doTime(obj);
	   
	if(obj.value==""){
		return false;
	}
	 if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")=="--"||document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "")<1){
	 	alert("请选择开始时间");
	 	return;       
	 }
	var thisTime = obj.value.replace(/-/g,"");
 
	if(thisTime<document.all.aae030.value.replace(/-/g,"")){
	alert("开始时间不能大于结束时间！");
	 
		obj.value="";
	}

}

function checktime(){
	var temp=document.all.aae013.value;
	var aae030=document.all.aae030.value.replace(/\s|\-/g, "");
	var d = Date.parseDate(aae030,'Ymd');
	var fDate=new Date(d.valueOf());
	fDate.setMonth(fDate.getMonth()+24);
	document.all.aae031.value=fDate.format("Y-m-d");
}

function printInfo(){
	var aaz267=document.all.aaz267.value;
	if(aaz267==""||aaz267==null){
		alert("请选择数据");
		return false;
	}
	odin.billPrint("JX03010204","","aaz267 "+aaz267,true);
}


