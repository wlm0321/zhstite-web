
 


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
	if(obj.value==""){
		return false;
	}
//	if(obj.value<document.all.aae127_str.value){
//		alert("开始时间不能大于结束时间！");
//		obj.value="";
//	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function query1(){
	
	if(document.all.aae016.value==""){
       alert("复核状态不能为空");
       return false;   
    }
  	 if(document.all.aae016.value=="1"||document.all.aae016.value=="2"){
       document.all.shtg.disabled=true;
       document.all.shbtg.disabled=true; 
    }else{
       document.all.shtg.disabled=false;
       document.all.shbtg.disabled=false;
    }
	odin.ext.getCmp('grid1').store.removeAll();
	var qemDTO = {};
    qemDTO.eke037 = document.all.eke037.value;
    qemDTO.ake003 = document.all.ake003.value;
	qemDTO.aaz107 = document.all.aaz107.value;
	qemDTO.aae016 = document.all.aae016.value;
	
	queryList(qemDTO,queryListSuccess,null); 			
  }
  function query(){
  aaz107all="";
  aae127_strall="";
  aae127_endall="";
  aae016all="";
  ake003all="";
  ywlxall="";
  	  	 if(document.all.aae016.value=="1" ){  
  	  	 	 document.all.shtg.disabled=true;   
  	  	 	 document.all.plshtg.disabled=true;  
  	  	 	 
        document.all.shbtg.disabled=false;  
  	  	  
    } if(document.all.aae016.value=="2" ){    
         	  document.all.shtg.disabled=false;  
         	  document.all.plshtg.disabled= false;  
       document.all.shbtg.disabled=true;  
    }
    
   if(document.all.aae016.value=="0" ){  
   	 document.all.shbtg.disabled=false;    
   	   document.all.plshtg.disabled= false;   
       document.all.shtg.disabled=false;   
    }
//  if(document.all.aae044.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
//     	alert("医院不能为空！");
//	    return false;
//  }
//   if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
//     	alert("医院不能为空！");
//	    return false;
//  }
   if(document.all.aae016.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
     	alert("审核状态不能为空！");
	    return false;
  }
  	var querySQL1="select d.ake003,d.ake005,d.ake001,d.ake006,c.eke047,a.aae044,d.aae030,d.aae016,a.aaz107,c.aka070 aka0701,c.ake002,to_char(to_number(c.aka065)) aka065,d.aka070,d.aka074,d.aka052,d.eke001,c.eke004 from  Ka02_temp2010 c, Ke12_temp2010 d,Kb01 a where a.aaz107=d.aaz107 and c.ake001=d.ake001 ";	
  	 
  	if(document.all.aae044.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		    document.all.aaz107all.value=document.all.aaz107.value;
  		 	querySQL1=querySQL1+"  and a.aaz107='" +document.all.aaz107.value+"' ";
           }
           if(document.all.aae016.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		    
  		 	querySQL1=querySQL1+"  and d.aae016='" +document.all.aae016.value+"'";
           }
           if(document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		   
  		 	querySQL1=querySQL1+"  and c.ake003=" +document.all.ake003.value;
           }
            if(document.all.akb023.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		    
  		 	querySQL1=querySQL1+"  and a.akb023=" +document.all.akb023.value;
           }
           if(document.all.aae127_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		    
  		 	querySQL1=querySQL1+"  and d.aae030>=" +document.all.aae127_str.value.replace(/(-)/g,"");
           }
           if(document.all.aae127_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		   
  		 	querySQL1=querySQL1+"  and d.aae030<=" +document.all.aae127_end.value.replace(/(-)/g,"");
           }
       //document.all.aae127_str.value=querySQL1;
		 odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL1,sqlType:"SQL"});
  	
  	
  	
  }
 function saveall(){
 		var obj ={};
 	// alert(document.all.aaz107all.value.length);
 	if(document.all.aaz107all.value.length<1){
 		alert("批量审核通过前先选择医院并查询");
 		return;
 	}
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/prematchdirectoryaudit/verifymedlist_time.jsp",obj,"help:no;status:yes;dialogWidth:25;dialogHeight:10");	
	if(rs){
		var dto={};
		dto.aae0301=rs.aae030;
		
 
 // alert(aaz107);
 	
  dto.aae044=document.all.aae044.value ;
  //alert(aaz107);
  
  dto.aae127_str=document.all.aae127_strall.value;
  dto.aae127_end=document.all.aae127_endall.value;
  dto.aae016=	document.all.aae016.value;
  dto.ake003=	document.all.ake003.value;
  dto.akb023=	document.all.akb023.value;//收费类别改成定点机构类别
 	saveToAll(dto,doSuccess,null);
 }
  
}

function save(){
	
	
	
		var obj ={};
		 
		 
	 document.all.flag.value ="1";
	
	
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			isCheck = true;
		}
	}
	if (isCheck == false) {
		alert("请选择数据");
	} else {



	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/prematchdirectoryaudit/verifymedlist_time.jsp",obj,"help:no;status:yes;dialogWidth:25;dialogHeight:10");	
	if(rs){
		document.all.aae0301.value=rs.aae030.replace(/(-)/g,"");
		
			odin.getCheckGridToJsonData("grid1"); 
	 
		odin.submit(document.PrematchDirectoryAuditForm, doSuccess, null);
	}
 
	return;
	
	}
	 
}
function doSuccess(){
	 
  	alert("操作成功！");
  	query();
}
function update(){
	 
	document.all.flag.value ="2";
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	 
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			isCheck = true;
		}
	}
	 
	if (isCheck == false) {
		alert("请选择数据");
	} else {
		odin.getCheckGridToJsonData("grid1");
		odin.submit(document.PrematchDirectoryAuditForm, doSuccess1, null);
	}
	 
}
function doSuccess1() {
	alert("操作成功");
	 
	query();
}




function getInfo(record,index){  
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	
	}	
}

