	
    var fileNameSim = "医院对应限制类项目列表";
	var sheetNameSim ="医院对应限制类项目列表";
    var querySQLSim = "";
	
	function getInfo(record,index){
		document.all.aaz231.value=record.get('key');
		document.all.ake002.value=record.get('value');  
	}
	
	function openQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openItemInfoCommonQueryAction.do",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:32");
		if(rs){
			odin.setSelectValue("aka120",rs.ake002);
			document.all.ake001.value=rs.ake001;
			document.all.ake002.value=rs.ake002;
		}
	}

function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}


function expPersonInfo(){ 
	querySQLSim = "select a.ake001 中心编码,b.eke013 省统一编码,b.ake002 中心名称,a.eka018 人群分类,a.aka057 自付比例,a.aae030 生效时间,a.aae031 失效时间,b.eke039 拼音编码,b.eke040 五笔编码, sbp_public.f_Get_Codeview('AAE100', b.aae100) 状态,a.aae013 备注 from ka23 a  , ka02 b where a.ake001=b.ake001" +
				   " union all " +
				   "select a.ake001 ,b.eke013,b.ake002,a.eka018,a.aka057,a.aae030,a.aae031,a.aae100,a.aae013 ,b.eke039 ,b.eke040, b.aae100,a.aae013 from ka23 a  , ka03 b where a.ake001=b.ake001"

	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}

function doAae031(obj){
 
	 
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
	return;
		obj.value="";
	}
 
}
	
	function query2(){
		var oiDTO = {};
  		query(oiDTO,query2Success,null); 
	}
	
	function query2Success(response){
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  		 
  			grid1Data[i].data.aaz235=response.data[i][0];//社保目录自付比例ID
  			grid1Data[i].data.ake001=response.data[i][1];//社保目录编码
  		    grid1Data[i].data.ake002=response.data[i][2];
  			grid1Data[i].data.eae020=response.data[i][3];//医保小险种
  			grid1Data[i].data.eka018=response.data[i][4];//普通人群需要申请
  			
            var aae030=response.data[i][5];
            var aae031=response.data[i][6];
     var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
     var b="";
     if(aae031!=null){
       var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
     } 		
        	grid1Data[i].data.aae030=a;//
  			 
  			grid1Data[i].data.aae031=b;//
  		 
  			grid1Data[i].data.aka057=response.data[i][7];//审批后自付比例
  		 	 
  			grid1Data[i].data.aae100=response.data[i][8];//当前有效标志
  			grid1Data[i].data.aae013=response.data[i][9];//备注
  			grid1Data[i].data.eke039=response.data[i][10];// 
  			grid1Data[i].data.eke040=response.data[i][11];// 
  			grid1Data[i].data.eke013=response.data[i][12];// 
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('grid1');
		var record=grid.getSelectionModel().getSelections()[0];
		document.all.aaz235.value=record.data.aaz235;
		odin.setSelectValue("aka120",record.data.ake002);
		document.all.ake001.value=record.data.ake001;
		document.all.ake002.value=record.data.ake002;
 
		 
		 	odin.setSelectValue("eka018",record.data.eka018);
		 	document.all.eae020.value=record.data.eae020;
		 //	odin.setSelectValue("eae020",record.data.eae020);
	 
		 document.all.aae030.value=record.data.aae030;
		 document.all.aae031.value=record.data.aae031;
		 document.all.aka057.value=record.data.aka057;	
		 	if(record.data.aae013!=null)	{									
		document.all.aae013.value=record.data.aae013;
		 	}else{
		 		document.all.aae013.value="";
		 	} 
	 
	}
	
	function save1(cxobj){	
		
		  							 	   if(MDParam.param1=='1'){
	 	 cxobj.disable();
	 	 return;
	 }
		/*var aaz231 = document.all.aaz231.value;
		var ake001 = document.all.ake001.value;
		var ake002 = document.all.ake002.value;
		var aae030 = document.all.aae030.value;
		var aae031 = document.all.aae031.value;
		var eka023 = document.all.eka023.value;
		
		var eka024 = document.all.eka024.value;
		var aae100 = document.all.aae100.value;
		var aae013 = document.all.aae013.value;
		var aaz256 = document.all.aaz256.value;
							
		var hliDTO={};
		
		hliDTO.aaz231=aaz231;
		hliDTO.ake001=ake001;
		hliDTO.ake002=ake002;		
		hliDTO.aae030=aae030;
		hliDTO.aae031=aae031;		
		hliDTO.eka023=eka023;
		hliDTO.eka024=eka024;		
		hliDTO.aae100=aae100;
		hliDTO.aae013=aae013;		
		hliDTO.aaz256=aaz256;
		
		save(hliDTO,doSuccess,null); */
		// alert(document.all.eae020.value);
		odin.submit(document.LimitedItemMgmtForm,doSuccess,null);		
	}
	
	function doSuccess(){
  		alert("操作完成");
  		odin.reset();
  		query2();
  	}
  	
  	function save2(cxobj){	
  							 	   if(MDParam.param1=='1'){
	 	 cxobj.disable();
	 	 return;
	 }
		document.all.aaz235.value="";
		odin.setSelectValue("aka120","");
		document.all.ake001.value="";
		document.all.ake002.value="";
		
		odin.setSelectValue("eka018","");
		//odin.setSelectValue("eae020","");
		//	document.all.eae020.value="";
		 document.all.aae030.value="";
		 document.all.aae031.value="";
 
		document.all.aka057.value="";
		 									
		document.all.aae013.value="";
	}
	
	function checkAka057 ()
     {	
     	var re = /^[0-9]+.?[0-9]*$/;   //判断字符串是否为数字     //判断正整数 /^[1-9]+[0-9]*]*$/   
	    if (!re.test(document.all.aka057.value))
	    {
	        alert("请输入正数");
	        document.all.aka057.value="";
	        return false;
	    }
	    if (document.all.aka057.value>1||document.all.aka057.value<0)
	    {
	        alert("自负比例需在0-1之间");
	        document.all.aka057.value="";
	        return false;
	    }
	  }
 
	  
	function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
} 



