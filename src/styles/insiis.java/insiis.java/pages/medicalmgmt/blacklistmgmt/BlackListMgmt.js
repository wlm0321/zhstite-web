
var fileNameSim = "人员限制名单导出";
var sheetNameSim ="人员限制名单导出";
var querySQLSim = "";
function checkRetrieAdminAudit(response){
	clear();
	var aac001=response.aac001;
	var aac003=response.aac003;
	document.all.aac001.value=aac001;
	document.all.aac003.value=aac003;
	odin.ext.getCmp('grid1').store.removeAll();
	getInfo();
}
function getInfo(){
	odin.ext.getCmp('grid1').store.removeAll();
//	if(document.all.aac001.value==""){
//		alert("请选择人员!");
//		return false;
//	}
	var blqDTO={};
		blqDTO.eaz025=document.all.eaz025.value;
		blqDTO.eaa032=document.all.eaa032.value;
		blqDTO.eaa033=document.all.eaa033.value;
		blqDTO.eaa034=document.all.eaa034.value;
		blqDTO.aae013=document.all.aae013.value;
		blqDTO.aac001=document.all.aac001.value;
 	queryInfo(blqDTO,getInfoSuccess,null);
 	
	querySQLSim="select sbp_public.f_Get_Codeview('EAZ025',a.eaz025) 限制类型,b.aac003 姓名,b.eac001 保险号,b.aae135 身份证号," +
				" to_char(a.eaa033,'yyyymmdd') 生效时间,to_char(a.eaa034,'yyyymmdd') 失效时间," +
				" sbp_public.f_Get_Codeview('EAE020',a.eae020) 险种,a.aae013 说明事项,d.aab004 参保单位 " +
				" from Kc53 a, Ac01 b, Ac20ac25 c, Ae10 d " +
				" where b.aac001 = a.aac001 and c.aaz159=a.aaz159 and d.Aaz001 = c.aaz001 and a.eaz026='1' and a.aae016='1' ";
	if(blqDTO.aac001 != null && blqDTO.aac001!=''){
		querySQLSim  += " and a.aac001="+blqDTO.aac001;
	}
	if(blqDTO.eaz025 != null && blqDTO.eaz025!=''){
		querySQLSim  += " and a.eaz025="+blqDTO.eaz025;
	}
	if(blqDTO.eaa032 != null && blqDTO.eaa032!=''){
		querySQLSim  += " and to_char(a.eaa033,'yyyymmdd')<="+blqDTO.eaa032+" and to_char(a.eaa034,'yyyymmdd')>="+blqDTO.eaa032;
	}
	if(blqDTO.eaa033 != null && blqDTO.eaa033!=''){
		querySQLSim  += " and to_char(a.eaa033,'yyyymmdd')>="+blqDTO.eaa033;
	}
	if(blqDTO.eaa034 != null && blqDTO.eaa034!=''){
		querySQLSim  += " and to_char(a.eaa034,'yyyymmdd')<="+blqDTO.eaa034;
	}
	if(blqDTO.aae013 != null && blqDTO.aae013!=''){
		querySQLSim  += " and a.aae013="+blqDTO.aae013;
	}
}
function getInfoSuccess(response){
	var gridStore=Ext.getCmp("grid1").store;
  	var gridData=new Array(response.data.blackList.length);
	for(var i=0;i<response.data.blackList.length;i++){		
		gridData[i]=new Ext.data.Record({});
  		gridData[i].data.check=false;
  		gridData[i].data.aaz308=(response.data.blackList[i])[0];
  		gridData[i].data.aac001=(response.data.blackList[i])[1];
  		gridData[i].data.eaz025=(response.data.blackList[i])[2];
  		gridData[i].data.aac003=(response.data.blackList[i])[3];
  		gridData[i].data.eac001=(response.data.blackList[i])[4];
  		gridData[i].data.aae135=(response.data.blackList[i])[5];
  		gridData[i].data.eaa033=(response.data.blackList[i])[6];
  		gridData[i].data.eaa034=(response.data.blackList[i])[7];
		gridData[i].data.eae020=(response.data.blackList[i])[8];
		gridData[i].data.aae013=(response.data.blackList[i])[9];
		gridData[i].data.aab001=(response.data.blackList[i])[10];
		gridData[i].data.eaz026=(response.data.blackList[i])[11];
		}
	gridStore.removeAll();
	gridStore.add(gridData);
	}
function saveBlack(){
	var aaz308=document.all.aaz308.value;
	if(aaz308==null||aaz308<=0){
		alert("请选择双击一条记录修改后再保存");
		return false;
	}
	document.all.flag.value="3";
	odin.submit(document.all.bForm,doSuccess,null);  
}
//新增黑名单
function addBlack(){
	var aac001=document.all.aac001.value;
	if(aac001=='' || aac001 == null){
		alert("请输入人员");
		return false;
	}
	var eaz025=document.all.eaz025.value;
	if(eaz025=='' || eaz025 == null){
		alert("请选择限制类型");
		return false;
	}
	var eaa033=document.all.eaa033.value;
	if(eaa033=='' || eaa033 == null){
		alert("请输入生效时间");
		return false;
	}
	var eaa034=document.all.eaa034.value;
	if(eaa034=='' || eaa034 == null){
		alert("请输入失效时间");
		return false;
	}
	document.all.flag.value="1";
	odin.submit(document.all.bForm,doSuccess,null);  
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
	  	    if(isCheck==true){
		  	    if(rs.get('eaz026')==null || rs.get('eaz026')==""){
		  	    	alert("第"+(i+1)+"人员未限制,无法删除!");
		  	       	return false;
		  	    }
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  		document.all.flag.value="2";
			odin.getCheckGridToJsonData("grid1"); 
            odin.submit(document.all.bForm,doSuccess,null);  
		}
	} 
function doSuccess(){
	alert("操作成功!");
	clear();
	getInfo();
}

///////////////有效期-开始年月
function checkEaa032(obj){
	var eaa032 = obj.value;
	eaa032=eaa032.replace(/\s|\-/g, "");//去掉所有空格及"-"
    if(eaa032!=''&&eaa032!=null){
       if(eaa032.length<8){
          alert("有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
          document.all.eaa032.value="";
          return false;
       }
    }
	doChangeDate(obj);
}
///////////////有效期-开始年月
function checkEaa033(obj)
{
	var eaa033 = obj.value;
	eaa033=eaa033.replace(/\s|\-/g, "");//去掉所有空格及"-"
    if(eaa033!=''&&eaa033!=null)
    {
       if(eaa033.length<8){
          alert("有效期开始日期格式过短，手动输时正确的格式为『19841028』！");
          document.all.eaa033.value="";
          return false;
       }
    }
	doChangeDate(obj);
}
///////////////有效期-结束年月
function checkEaa034(obj){
	var eaa033=document.all.eaa034.value;
	if(eaa033=='' || eaa033 == null){
		alert('请先输入生效时间');
   	}
	var eaa034 = obj.value;
	eaa034=eaa034.replace(/\s|\-/g, "");//去掉所有空格及"-"
    if(eaa034!=''&&eaa034!=null){
		if(eaa034.length<8){
			alert("失效日期格式过短，手动输时正确的格式为『19841028』！");
          	document.all.eaa034.value="";
          	return false;
		}
		if(eaa034<eaa033){
       		alert("失效时间不能早于生效时间，请重新输入");
          	document.all.eaa034.value="";
          	return false;
		}
	}
	doChangeDate(obj);
}
//////////////对时间格式的控制///////////////////
function doChangeDate(obj){
	var date=obj.value;
	date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
	date = Date.parseDate(date,'Ymd');
	obj.value = date.format('Ymd');
}

function clear(){
	odin.setSelectValue("eaz025","");
	document.all.eaa032.value="";
	document.all.eaa033.value="";
	document.all.eaa034.value="";
	document.all.aae013.value="";
	document.all.aaz308.value=0;
}
function afterdbclick(grid,rowIndex,e){
	var ds=grid.store.data;
	document.all.aaz308.value=ds.itemAt(rowIndex).get("aaz308");
	odin.setSelectValue("eaz025",ds.itemAt(rowIndex).get("eaz025"));
	var aae013=ds.itemAt(rowIndex).get("aae013");
	if(aae013==null){
		document.all.aae013.value="";
	}
	else{
		document.all.aae013.value=aae013;
	}
	document.all.eaa033.value=ds.itemAt(rowIndex).get("eaa033");
	document.all.eaa034.value=ds.itemAt(rowIndex).get("eaa034");
    document.all.aac001.value=ds.itemAt(rowIndex).get("aac001");
}

function expMyExcel(){
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}
    
    
    
    
    
    
    
    
    
	

