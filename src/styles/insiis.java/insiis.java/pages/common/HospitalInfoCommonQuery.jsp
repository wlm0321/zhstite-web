<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<title>医院基本信息通用查询</title>
<odin:head/>
<script type="text/javascript" src="getHospitalInfoStub.js"></script>
<script type="text/javascript" src="HospitalInfoCommonQuery.js"></script>
<script type="text/javascript">
	function doDbClick(){
		var grid=Ext.getCmp('queryList');
		//alert(grid == null);
		var record=grid.getSelectionModel().getSelections()[0];
		//alert(record.data.aaz107);
		if(record){
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
	function query1(){
	document.all.flag.value='1' ;
	query();
	}
	function query(){
		odin.ext.getCmp('queryList').store.removeAll();
		var akb020=document.all.akb020.value;
		var aae100=document.all.aae100.value;
		var aae044=document.all.aae044.value;
		var aka101=document.all.aka101.value;
		var aac001=document.all.aac001.value;
		var aka130=document.all.aka130.value;
		var akb022=document.all.akb022.value;
		var akb023=document.all.akb023.value;
		var aaa027=document.all.aaa027.value;
		var flag=document.all.flag.value;
		 
		var dto={};
			dto.akb020=document.all.akb020.value;
			dto.aae100=document.all.aae100.value;
			dto.aae044=document.all.aae044.value;
			dto.aka101=document.all.aka101.value;
			dto.aac001=document.all.aac001.value;
			dto.aka130=document.all.aka130.value;
			dto.akb022=document.all.akb022.value;
			dto.akb023=document.all.akb023.value;
			dto.aaa027=document.all.aaa027.value;
			var aae031 =document.all.aae031.value;
		    var aae031p=aae031.replace("-","");
		    dto.aae031=aae031p.replace("-","");
		 	var aae030 =document.all.aae030.value;
			var aae030p=aae030.replace("-","");
		  	dto.aae030=aae030p.replace("-","");
			dto.flag=document.all.flag.value;
  		getHospitalInfo(dto,querySuccess,null);
	}
	 function eae055Change(){
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('aaa027','EAE056',null,filter);
		odin.setSelectValue("aaa027","");
	}
	
</script>
</head>
<body>
<odin:base>
<odin:groupBox title="查询条件">
	<table align="left" width="98%" >
	<odin:tabLayOut/>
	<tr>
		<odin:textEdit property="akb020" label="医疗机构编号" size="21"/>
		<odin:textEdit property="aae044" label="医疗机构名称"  size="21"/>
		<odin:select property="aka101" label="等级" codeType="AKA101"  size="13"/>
		<odin:select  property="akb023" codeType="akb023"  label="类别"  size="17"/>
	
	</tr>
	<tr>
	 <odin:select property="eae055" codeType="EAE055" label="省"   size="17" onchange="eae055Change"/>
     <odin:select property="aaa027" codeType="EAE056" label="市"   size="17"   colspan="2"/>  
	
		<odin:select  property="akb022" codeType="akb022" label="定点机构类型" value="1"  size="13" colspan="2"/>
	   <odin:select property="aae100" codeType="AAE100" label="状态"   size="17"  value="1"  colspan="2"/>  
		 
	</tr>
	</table>
</odin:groupBox>
<odin:hidden property="aac001" value='<%=request.getParameter("a")%>'/>
<odin:hidden property="aka130" value='<%=request.getParameter("b")%>'/>
<odin:hidden property="flag" value='<%=request.getParameter("c")%>'/>
<odin:hidden property="aae031" value='<%=request.getParameter("d")%>'/>
<odin:hidden property="aae030" value='<%=request.getParameter("e")%>'/>
<odin:gridSelectColJs name="aka101" codeType="AKA101"/>
<odin:gridSelectColJs name="akb022" codeType="akb022"/>
<odin:gridSelectColJs name="aae100" codeType="aae100"/>
<odin:grid property="queryList" title="查询结果" isFirstLoadData="false"   rowDbClick="doDbClick" autoFill="true" forceNoScroll="false" 
	width="860" height="360">
	<odin:gridJsonDataModel id="aaz107" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="aaz107" />
	  	<odin:gridDataCol name="akb020"/>
	  	<odin:gridDataCol name="aae044"/>
	  	<odin:gridDataCol name="akb022"/>
	  	<odin:gridDataCol name="aae100"/>
	  	<odin:gridDataCol name="aaa161" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="医疗机构ID" hidden="true" dataIndex="aaz107" />
		<odin:gridColumn  header="医疗机构编号" dataIndex="akb020" width="20"/>
		<odin:gridColumn  header="医疗机构名称" dataIndex="aae044" width="80"/>	
		<odin:gridColumn  header="等级" dataIndex="aka101" editor="select" codeType="AKA101" width="20" />
		<odin:gridColumn  header="定点机构类型" dataIndex="akb022" editor="select" codeType="akb022" width="20"  />
		<odin:gridColumn  header="状态" dataIndex="aae100" editor="select" codeType="aae100" isLast="true" width="20" />
		
		
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:grid>
<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
    			<td width="60"><odin:button text="查询" handler="query1"/></td>
    			<td width="60"><odin:button text="确定" handler="doDbClick"/></td>
    			<td width="60"><odin:button text="取消" handler="cancel"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 
<script>
Ext.onReady(function(){
	//   转院住院                                                     普通门诊                         普通住院                                           转院门诊 
	if('<%=request.getParameter("b")%>'=="12"||'<%=request.getParameter("b")%>'=="21" ||
		'<%=request.getParameter("b")%>'=="13"||'<%=request.getParameter("b")%>'=="28" ||'<%=request.getParameter("b")%>'=="23" ||
		'<%=request.getParameter("b")%>'=="15"||'<%=request.getParameter("b")%>'=="16" ||
		'<%=request.getParameter("b")%>'=="22"||'<%=request.getParameter("b")%>'=="24" ){
		query();
	}
	if('<%=request.getParameter("k")%>'=="1"){
		odin.setSelectValue("akb022",9);
	}
});
</script>
</odin:base>
</body>
</html>

