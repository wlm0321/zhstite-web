<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
  
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单位清算</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="danweiqingsuan.js"></script>
<script type="text/javascript" src="getInfoStub.js"></script>
<script defer="defer" language="javascript"> 

</script>

</head>
<body>

<odin:base>  

	<div id="btnToolBarDiv" style="height: 0"></div>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区" />		
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:fill />
		<odin:buttonForToolBar text="查询" handler="getAc43"/>	
		<odin:fill />
		<odin:buttonForToolBar text="保存" handler="save"/>
		<odin:fill />
		<odin:buttonForToolBar text="清屏" handler="clear" isLast="true"/>
	</odin:toolBar>

	
  <odin:form action="/com/insigma/siis/local/module/oldagemgmt/danweiqingsuan/SaveAction.do?method=save" method="post">  
  <odin:hidden property="aab004s"/>    
  <odin:hidden property="aab001s"/>  
 
	 
	<odin:groupBox title="查询条件">
	<table>
		<tr>
			 <tags:BasicCorpInfoSimple  dispWidth="230" selectSuccess="getdanwei"/>
		</tr>
	</table>
	</odin:groupBox>
	
	<odin:groupBox title="清算数据">
	<table>
		<tr>
			 <odin:textEdit property="zfze" label="社保支付金额"></odin:textEdit>
			 <odin:textEdit property="dwyj" label="单位应缴"></odin:textEdit>
			 <odin:textEdit property="gryj" label="个人应缴"></odin:textEdit>
		</tr>
		<tr>
			 <odin:textEdit property="yjze" label="应缴总额"></odin:textEdit>
			 <odin:textEdit property="yjzfce" label="应缴与支付差额"></odin:textEdit>
		</tr>
	</table>
	</odin:groupBox>
	
	<odin:groupBox title="收支账户">
	<table>
		<tr>
			 <odin:select property="aae008" label="银行" codeType="AAE008"></odin:select>
			 <odin:textEdit property="aae009" label="户名"></odin:textEdit>
			 <odin:textEdit property="aae010" label="账户"></odin:textEdit>
		</tr>
		<tr>
			 <odin:textEdit property="aae133" label="收款人"></odin:textEdit>
			 <odin:textEdit property="aae136" label="收款人证件"></odin:textEdit>
		</tr>
	</table>
	</odin:groupBox>
	 </odin:form>
	<!-- 
	<odin:gridSelectColJs name="aaa082" codeType="AAA082"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="bjhsnm" codeType="BJHSNM"></odin:gridSelectColJs>
	<odin:editgrid  property="grid1" title="当前账户" height="450" width="799" pageSize="500"
			autoFill="false" url="/common/pageQueryAction.do?method=query" topBarId="myToolBar1">
		<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			<odin:gridDataCol name="check" />
			<odin:gridDataCol name="aab001" />
			<odin:gridDataCol name="aaz001" />
			<odin:gridDataCol name="aab019" />
			<odin:gridDataCol name="aab030" />
			<odin:gridDataCol name="aab020" />
			<odin:gridDataCol name="aab004" />
			<odin:gridDataCol name="zfze" />
			<odin:gridDataCol name="dwyj" />
			<odin:gridDataCol name="gryj" />
			<odin:gridDataCol name="yjze" />	
			<odin:gridDataCol name="aae008" />
			<odin:gridDataCol name="aae009" />
			<odin:gridDataCol name="aae010" />
			<odin:gridDataCol name="aae133" />
			<odin:gridDataCol name="aae136" />		
			<odin:gridDataCol name="aaa082" />
			<odin:gridDataCol name="yjzfce" isLast="true" />
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true"/>			
			<odin:gridColumn header="单位id" width="80" dataIndex="aaz001" hidden="true" edited="false" />	
			<odin:gridColumn header="单位类型" width="80" dataIndex="aab019" hidden="true" edited="false" />	
			<odin:gridColumn header="税号" width="80" dataIndex="aab030" hidden="true" edited="false" />	
			<odin:gridColumn header="经济类型" width="80" dataIndex="aab020" hidden="true" edited="false" />	
			<odin:gridColumn header="单位编码" width="80" dataIndex="aab001"  edited="false" />	
			<odin:gridColumn header="单位名称" width="100" dataIndex="aab004"  edited="false" />
			<odin:gridColumn header="账户类型" width="140" dataIndex="aaa082"  edited="true" editor="select" codeType="AAA082" />
			<odin:gridColumn header="银行" width="100" dataIndex="aae008"  edited="true" editor="select" codeType="AAE008"/>	
			<odin:gridColumn header="户名" width="100" dataIndex="aae009"  edited="true" editor="text"/>	
			<odin:gridColumn header="账户" width="120" dataIndex="aae010"  edited="true" editor="text"/>	
			<odin:gridColumn header="收款人" width="100" dataIndex="aae133"  edited="true" editor="text"/>	
			<odin:gridColumn header="收款人证件" width="120" dataIndex="aae136"  edited="true" editor="text"/>	
			<odin:gridColumn header="社保支付金额" width="80" dataIndex="zfze" edited="false" />		
			<odin:gridColumn header="单位应缴" width="80" dataIndex="dwyj"  edited="false" editor="number" />
			<odin:gridColumn header="个人应缴" width="80" dataIndex="gryj"  edited="false" editor="number" />
			<odin:gridColumn header="应缴总额" width="80" dataIndex="yjze"  edited="false" editor="number" />			
			<odin:gridColumn header="应缴与支付差额" width="80" dataIndex="yjzfce"  edited="false"  isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
	{
       'totalCount':0,
		'data':[]
    }
</odin:gridJsonData>
	</odin:editgrid>
	 -->
</odin:base>
</body>
</html>



