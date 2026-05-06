<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="DiseaseCategoryMgmt.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill />
	<odin:opLogButtonForToolBar/>
		<odin:separator/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query2"/>
	<odin:separator/>
	<odin:buttonForToolBar text="新增(<U>N</U>)" handler="save2"/>
	<odin:separator/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save1"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
<odin:keyMapItem key="Q" alt="true" fn="query2"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true" fn="save1"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true" fn="save2" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/diseasecategorymgmt/SaveAction.do?method=save" method="post">

<odin:gridSelectColJs name="ekz020" codeType="EKZ020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:grid property="grid1" autoFill="true" title="疾病分类信息" width="768" height="240" rowDbClick="doDbClick" >
<odin:gridJsonDataModel>
		  <odin:gridDataCol name="aka122" />
		  <odin:gridDataCol name="ekz020" />
		  <odin:gridDataCol name="ekz021" /> 
		  <odin:gridDataCol name="aka020" />
		  <odin:gridDataCol name="aka021" />
		  <odin:gridDataCol name="aae100" /> 
		  <odin:gridDataCol name="ekz019" /> 
		  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>     
 <odin:gridRowNumColumn />
		  <odin:gridColumn  header="病种分类编码" dataIndex="aka122" width="100"/>
		  <odin:gridColumn  header="疾病大类" dataIndex="ekz020" editor="select" codeType="EKZ020" width="100"/>
		  <odin:gridColumn  header="病种分类名称" dataIndex="ekz021" width="100"/>
		  <odin:gridColumn  header="拼音简码" dataIndex="aka020" width="100"/>
		  <odin:gridColumn  header="五笔简码" dataIndex="aka021" width="100"/>
		  <odin:gridColumn  header="有效标志" dataIndex="aae100" editor="select" codeType="AAE100" width="80"/>
		  <odin:gridColumn hidden="true" header="病种分类ID" dataIndex="ekz019" width="100"/>
		  <odin:gridColumn  header="备注" dataIndex="aae013" isLast="true" width="150"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	 	{
	        data:[]
	    }				
</odin:gridJsonData>		
</odin:grid>
	  
	  
	  <odin:groupBox title="疾病明细信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut /> 
			   <tr>
			     <odin:textEdit property="aka122" label="病种分类编码" readonly="true"/>
			     <odin:textEdit property="ekz021" label="病种分类名称" onblur="getIme1()" required="true" />
			     <odin:select property="ekz020" label="疾病大类" codeType="EKZ020" required="true"/>
			   </tr>	
			   <tr>
			     <odin:textEdit property="aka020" label="拼音简码" readonly="true"/>
			     <odin:textEdit property="aka021" label="五笔简码" readonly="true" />
				 <odin:select property="aae100" label="有效标志" required="true" codeType="AAE100"/>
			   </tr>
			   <tr>
			     <odin:textEdit property="aae013" label="备注" colspan="4" width="420"/>	
			     <odin:hidden property="ekz019"/>		
			   </tr>	   
			</table>
		</odin:groupBox>

</odin:form>
<script>
//	Ext.onReady(function(){
//		query2();		
//	}); 
</script>
</odin:base>
</body>
</html>

