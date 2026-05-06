<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医疗机构科室维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }	
</script>
<script type="text/javascript" src="queryInfoStub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="Institusection.js"></script>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="新增项目(<U>N</U>)"  handler="save2"/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save1"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="Q" alt="true" fn="query3"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save1"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="save2" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/institusection/SaveAction.do?method=save" method="post">

				<odin:groupBox title="科室查询">
					<table border="0" id="myform" align="center" width="100%"
						cellpadding="0" cellspacing="0">
						<odin:tabLayOut/>				
						<tr>
							<odin:textEdit property="sakf002" label="科室名称" /> 
							<td></td>
							<td align="left"><odin:button text="查询(<U>Q</U>)" handler ="query3"/></td>
							<td></td>
							<td></td>
						</tr>
					</table>
				</odin:groupBox>

						<odin:gridSelectColJs name="ekf003" codeType="EKF003"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
						<odin:grid property="grid1" title="科室信息" rowDbClick="doDbClick" autoFill="true" width="780" height="300" >
						  <odin:gridJsonDataModel >
						  <odin:gridDataCol name="akf001" />
						  <odin:gridDataCol name="akf002" />
						  <odin:gridDataCol name="ekf003" />
						  <odin:gridDataCol name="aka020" />
						  <odin:gridDataCol name="aka021" />
						  <odin:gridDataCol name="aae100" isLast="true"/> 
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  <odin:gridColumn  header="科室编号" dataIndex="akf001" width="100"/>
						  <odin:gridColumn  header="科室名称" dataIndex="akf002" editor="text" width="100"/>
						  <odin:gridColumn  header="科室分类" hidden="true" dataIndex="ekf003" codeType="EKF003" editor="select" width="100"/>
						  <odin:gridColumn  header="拼音助记码" dataIndex="aka020"  width="100"/>
						  <odin:gridColumn  header="五笔助记码" dataIndex="aka021"  width="100"/>
						  <odin:gridColumn  header="有效标志" dataIndex="aae100" width="80" codeType="AAE100" editor="select" isLast="true"/>
						</odin:gridColumnModel>
						<odin:gridJsonData>
						        {
						        	data:[]
						    	}
						</odin:gridJsonData>		
						</odin:grid>    
						
						
					<odin:groupBox title="科室明细信息">
						<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
						<odin:tabLayOut /> 
						   <tr>
						     <odin:textEdit property="akf001" label="科室编号" readonly="true"/>
						     <odin:textEdit property="akf002" label="科室名称" onblur="getInfo()" required="true" />		
						     <odin:select property="aae100" codeType="AAE100" required="true" label="有效标志" />		 
							 <odin:hidden property="ekf003" />
						   </tr>
						   <tr>	
						   	 <odin:textEdit property="aka020" readonly="true" label="拼音简码" />
						     <odin:textEdit property="aka021" readonly="true" label="五笔简码" />		
							 
						   </tr>		   
						</table>
					</odin:groupBox>             			
							    
</odin:form>
<script>
	Ext.onReady(function(){
		query2();		
	});
</script>			
</odin:base>
</body>
</html>

