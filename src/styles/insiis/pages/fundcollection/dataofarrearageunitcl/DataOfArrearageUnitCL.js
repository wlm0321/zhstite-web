
var fileNameSim = "单位欠费明细导出";
var sheetNameSim ="单位欠费明细导出";
var querySQLSim = "";
    
    
	
	var rs; 
	
	function getOrgInfo(response){
		var aaz001=response.data.aaz001;
		var aae100=document.all.aae100.value;
		if(aaz001!="")
			document.all.aaz001_bs.value = aaz001;
	 		getOrgPerson(aaz001,aae100,getOrgPersonSuccess,null);
	}
	 
	
	function getOrgPersonSuccess(response)
	{
		    rs=response; 
  			fillgrid();
	}
	
	function query(){
		    var aaz001=document.all.aaz001_bs.value;
		    var aae100=document.all.aae100.value;
	 		getOrgPerson(aaz001,aae100,getOrgPersonSuccess,null);
	}
	
	
	function fillgrid()
	{
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(rs.data.length);
		if(rs.data.length>0&&rs!=null)
  		{   
	  		for(var i=0;i<rs.data.length;i++){
	  			grid1Data[i]=new Ext.data.Record({});
	  			grid1Data[i].data.check = false; 
	  			grid1Data[i].data.aab001 = rs.data[i].aab001;
	  			grid1Data[i].data.aab030 = rs.data[i].aab030;
	  			grid1Data[i].data.aab004 = rs.data[i].aab004;
	  			grid1Data[i].data.aae140 = rs.data[i].aae140;
	  			grid1Data[i].data.aae035 = rs.data[i].aae035;
	  			grid1Data[i].data.aae160 = rs.data[i].aae160;   
	  			grid1Data[i].data.aaz001 = rs.data[i].aaz001; 
	  			grid1Data[i].data.aae100 = rs.data[i].aae100;  
	  			grid1Data[i].data.swcjsj = rs.data[i].swcjsj;
	  			grid1Data[i].data.dyclbj = rs.data[i].dyclbj;
	  			grid1Data[i].data.aae036 = rs.data[i].aae036;
	  			grid1Data[i].data.prseno = rs.data[i].prseno;
	  		}
  		}
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data); 
	}
	
//////////////////////智能获取单位信息/////////////////////////////////
	function orgSearch(){
		var rs=OrgIntelligentSearch();
		if(rs!=null&&rs.data.aaz001!=null&&rs.data.aaz001!="")
			getOrgInfo(rs);
	}
	function save()
	{
		odin.ext.getCmp('grid1').stopEditing();
    	odin.getGridJsonData("grid1");
    	odin.submit(DataOfArrearageUnitCLForm,sucful,null);
	}
	function sucful()
	{
		alert("保存成功");
		clear();
		return false;
	}
	function clear()
	{
		odin.reset();
	}
    
	function expBank(){ 
		var aae002=document.all.aae002.value;
		querySQLSim=" Select D.AAB001 单位编码 ,E.AAB004 单位名称,d.aab030 税号,(select aaa103 from aa10 where aaa100 ='AAE140' and aaa102 = a.aae140)  险种,f.aac003 姓名,f.aae135 身份证号,SUM(A.AAE020+A.AAE022) 欠费金额 "
 				+ " from AC43 A, AB10 B, AD10 C,AB01 D,AE10 E,ac01 f "
 				+ " WHERE A.EAZ058 = B.EAZ058 AND A.EAZ035 = B.EAZ035 AND B.EAD001 = C.EAD001 AND A.AAZ001 = D.AAZ001 "
 				+ " AND D.AAZ001 = E.AAZ001 AND C.AAA121 = 'A10020' AND C.EZD001 <> '29' AND C.AAE140 = '20'"
 				+ " AND C.AAB033 = '2' AND B.AAB033 = '2' AND A.AAE140 = '20'  "
 				+ " and a.aac001 = f.aac001 AND A.AAE078 = 0 AND A.AAE017 = 0  AND A.EAC002 = 0  AND C.AAE002 =    " +aae002 
 				+ "  AND C.AAE002 <= SBP_COMMON.F_AddMonths(TO_CHAR(SYSDATE, 'YYYYMM'), -2) "
 				+ "  AND NOT EXISTS(SELECT 1 FROM KK06 WHERE AAB001=D.AAB001 AND AAE100=1 AND AAE036 IS NULL) "
 				+ " GROUP BY D.AAB001,E.AAB004,d.aab030,a.aae140,f.aac003,f.aae135 ";
				odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
	}
	
	
	
	
	
	

