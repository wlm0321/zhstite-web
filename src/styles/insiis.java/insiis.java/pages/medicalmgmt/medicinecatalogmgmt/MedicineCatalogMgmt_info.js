function getIme1(){ //药品名重复登记
	var ake002;
	ake002=document.all.ake002.value;
	if(ake002.replace(/(^\s*)|(\s*$)/g, "").length>0){ 
		getIme(ake002.replace(/(^\s*)|(\s*$)/g, ""),getImeSuccess,null);
	}
}  
    
function getImeSuccess(response){
	document.all.eke039.value=response.data.aka020;
	document.all.eke040.value=response.data.aka021;		
}
	
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
function doTime(obj){
	var thisTime = obj.value.replace(/(^\s*)|(\s*$)/g, "");
	if(thisTime==""){
		obj.value="";
	}
	else{
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		date = Date.parseDate(date,'Ymd');
		obj.value = date.format('Y-m-d');
	}	
}  
function doAae030(obj){
	doTime(obj);
	if(document.all.biaoji.value=='0'){
		var thisTime = obj.value.replace(/\s|\-/g, "");
        var date=SysParam.sysdate;
		var year=date.getYear();
		var month=date.getMonth()+1;
		var day=date.getDate();	
		if(month<10){
			month="0"+month;
		}
		if(day<10){
			day="0"+day;
		}
		var dateValue=year+""+month+""+day;
		if(thisTime<dateValue){
			alert("开始时间不能小于今天");
			obj.value="";
			return;
		}
	}
}

function doAae031(obj){
	doTime(obj);
	if(document.all.biaoji.value=='-1'){//停止
		var thisTime = obj.value.replace(/\s|\-/g, "");
		if(thisTime<document.all.aae030.value.replace(/\s|\-/g, "")){
			alert("结束时间不能早于今天");
			obj.value="";
			return;
		}
	}
	
}    
function ge(){
	if(document.all.ake001.value.replace(/\s|\-/g, "").length<3){
		var medDTO={};
			medDTO.ake001=document.all.ake001.value.replace(/\s|\-/g, "");
		getAke001(medDTO,succ,null);
	}
}	

function toNewAdd(){//  新增情况
	odin.setDateReadOnly("aae031",true);
	document.all.aae031.readOnly=true;
	var date=SysParam.sysdate 	;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+""+mm+""+dd;
	document.all.aka022.checked=true;//因公出差	 
	document.all.ala011.checked=true;//工伤  
	document.all.ama011.checked=true;//生育		 
	document.all.aka033.checked=true;//居民医疗
	document.all.aka035.checked=false;//居民医疗
	odin.addGridRowData('grid1',{aaz235:'', eka018:10,aka065:1,aka057:'0',aae030:sysdate,aae031:'' ,aae100:1});		//自负比例
    odin.addGridRowData('grid1',{aaz235:'', eka018:30,aka065:1,aka057:'0',aae030:sysdate,aae031:'' ,aae100:1});
    odin.addGridRowData('grid1',{aaz235:'', eka018:40,aka065:1,aka057:'0',aae030:sysdate,aae031:'' ,aae100:1});
    odin.addGridRowData('grid1',{aaz235:'', eka018:60,aka065:1,aka057:'0',aae030:sysdate,aae031:'' ,aae100:1});
    odin.addGridRowData('grid1',{aaz235:'', eka018:70,aka065:1,aka057:'0',aae030:sysdate,aae031:'' ,aae100:1});
    odin.addGridRowData('grid1',{aaz235:'', eka018:80,aka065:1,aka057:'0',aae030:sysdate,aae031:'' ,aae100:1});
	odin.addGridRowData('grid2',{eae020:'',aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:''});
}

function succ(response){
	document.all.ake001.value=response.data;
}	
	
function save1(){
	var medDTO={}
 		medDTO.biaoji=document.all.biaoji.value;
 		medDTO.ake001=document.all.ake001.value;
 		medDTO.aae030=document.all.aae030.value.replace(/(-)/g,"");
 		medDTO.aae031=document.all.aae031.value.replace(/(-)/g,"");
 		medDTO.ake001_o=document.all.ake001_o.value;
  		medDTO.ake002=document.all.ake002.value;
  		medDTO.ake002_o=document.all.ake002_o.value;
	getRepeat(medDTO ,success,null);
}

function success(response){
	var errmsg=response.data.errmsg;
	var flag=response.data.flag;
	if(flag=='-1'){
		alert("该"+errmsg+"已存在请修改");
	}else{
		odin.getGridJsonData("grid2");	
		odin.getGridJsonData("grid1");	
		odin.getGridJsonData("grid3");	
		if(document.all.aka022.checked==true){
		 document.all.aka022Flag.value="1";
		}else{
			document.all.aka022Flag.value="0";
		}
		if(document.all.ala011.checked==true){
		  	document.all.ala011Flag.value="1";
		}else{
			document.all.ala011Flag.value="0";
		}
		if(document.all.ama011.checked==true){
		  	document.all.ama011Flag.value="1";
		}else{
			document.all.ama011Flag.value="0";
		}
		if(document.all.aka033.checked==true){
		  	document.all.aka033Flag.value="1";
		}else{
			document.all.aka033Flag.value="0";
		}
		if(document.all.aka035.checked==true){
		  	document.all.aka035Flag.value="1";
		}else{
			document.all.aka035Flag.value="0";
		}
		odin.submit(document.MedicineCatalogMgmtForm,doSuccess,null);
	} 
}

function doSuccess(){
	window.returnValue="1"; //查询
	if(document.all.biaoji.value=='0'){//新增 
		alert("保存成功");
	   	odin.formClear(document.MedicineCatalogMgmtForm);
  		odin.ext.getCmp('grid2').store.removeAll();
  		odin.ext.getCmp('grid1').store.removeAll();
  		document.all.biaoji.value='0';
  		toNewAdd();
	  	odin.setSelectValue("aka064",'0');
	  	odin.setSelectValue("aka036",'0');
	  	odin.setSelectValue("aka031",'0');
	  	odin.setSelectValue("aka032",'0');
	  	odin.setSelectValue("ake004",'0');
	  	odin.setSelectValue("aae100",'1');
  	 	odin.setSelectValue("aka034",'0');
    	odin.setSelectValue("aka038",'1');
	}else{
    	alert("保存成功");
	}
	
}
	
function doInitWin(){
	if(obj.xianshi==1){
		document.getElementById("myform").style.display="none"; 
	}
 	MDPARAM = obj.MDPARAM;
 	if(obj.biaoji==1||obj.biaoji==-1){ // 修改   停止
		if(obj.biaoji==1){
			odin.setDateReadOnly("aae030",true);
			document.all.aae030.readOnly=true;
			odin.setDateReadOnly("aae031",true);
			document.all.aae031.readOnly=true;
 			document.all.biaoji.value='1';
     		document.all.ake001.readOnly=true;
		}else{
			odin.setDateReadOnly("aae030",true);
		 	document.all.aae030.readOnly=true;
	  		document.all.ake001.readOnly=true;
	  		document.all.ake002.readOnly=true;
	  		document.all.eke013.readOnly=true;
	  		document.all.aka061.readOnly=true;
		    document.all('aka064_combo').readOnly = true
			odin. setComboReadOnly ('aka064',true);
			document.all('aka063_combo').readOnly = true;
			odin. setComboReadOnly ('aka063',true);
			document.all('aka036_combo').readOnly = true;	    
			odin. setComboReadOnly ('aka036',true);
			document.all('aka031_combo').readOnly = true;		    
			odin. setComboReadOnly ('aka031',true);
			document.all('aka032_combo').readOnly = true;	
			odin. setComboReadOnly ('aka032',true);
			document.all.aka068.readOnly=true;
			document.all.eke047.readOnly=true;
			document.all.aka052.readOnly=true;
			document.all.aka070.readOnly=true;
			document.all.aka074.readOnly=true;
			document.all.eke003.readOnly=true;
			document.all.eke004.readOnly=true;
			document.all.eke001.readOnly=true;
			document.all('ake004_combo').readOnly = true;	
			odin. setComboReadOnly ('ake004',true);
			document.all('aae100_combo').readOnly = true;	
			odin. setComboReadOnly ('aae100',true); 
			odin. setComboReadOnly ('aae100',true); 
			document.all.aae013.readOnly=true;
			document.all.eke005.readOnly=true;
		    document.all('aka022').disabled=true;
		   	document.all('ala011').disabled = true; 
		  	document.all('ama011').disabled = true; 
		  	document.all('aka033').disabled = true; 
		  	document.all('aka035').disabled = false; 	
		 	document.all.biaoji.value='-1'; 	//停止	
		}  
		var ake001=obj.ake001;		
		if(ake001!=""){
			findAcountInfo(ake001,queryMedInfoSuccess,null);
		}
	}else{
 		document.all.biaoji.value='0';
		toNewAdd();
	}
}		



