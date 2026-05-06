<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>社保退费</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="shebaotuifei.js"></script>
<script type="text/javascript" src="searchPersonInfoStub.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:form action="/com/insigma/siis/local/module/chengxiangliangfei/yanglaotuifei/SaveAction.do?method=save" method="post">
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar   text="查询" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="变动信息">
	        <odin:select property="tfyy" label="退费原因" codeType="TFYY"  editor="false"  required="true" />  		     
     </odin:groupBox>
     
	<odin:hidden property="aac001"/>
	<odin:hidden property="saveData"/>
	<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
	<odin:editgrid property="grid" topBarId="myToolBar1" title="险种明细" width="780" height="380" autoFill="false" >
	<odin:gridJsonDataModel>
	 		<odin:gridDataCol name="check" />
			<odin:gridDataCol name="eaz035" /> 
			<odin:gridDataCol name="aac001" />
			<odin:gridDataCol name="aae140" />
			<odin:gridDataCol name="aae003" />
			<odin:gridDataCol name="aae022" />
			<odin:gridDataCol name="aae026" />
			<odin:gridDataCol name="aae024" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="selectall" gridName="grid" dataIndex="check" editor="checkbox" edited="true"/>	
			<odin:gridColumn header="人结算号凭证号保险明细ID" width="170" dataIndex="eaz035" />
			<odin:gridColumn header="人员ID" width="60" dataIndex="aac001"  />
			<odin:gridColumn header="险种类型" width="60" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" />
			<odin:gridColumn header="对应费款所属期" width="100" dataIndex="aae003" edited="false" />
			<odin:gridColumn header="个人应缴金额" width="100" dataIndex="aae022" edited="false" />
			<odin:gridColumn header="其他来源一应缴金额"  width="120" dataIndex="aae026" edited="false"/>	
			<odin:gridColumn header="财政应拨款金额" width="120" dataIndex="aae024" isLast="true" edited="false"/>		
		</odin:gridColumnModel>
<odin:gridJsonData>
	{
       'totalCount':0,
		'data':[]
    }
</odin:gridJsonData>

</odin:editgrid>

</odin:form>
</odin:base>
</body>
</html>

