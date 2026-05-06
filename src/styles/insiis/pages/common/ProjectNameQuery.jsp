<%@ page language="java" contentType="text/html; charset=GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%String akc021=request.getParameter("akc021"); %>
<html>
<head>
<title>医院基本信息通用查询</title>
<odin:head/>
<script type="text/javascript" src="getProjectNameStub.js"></script>
<script type="text/javascript" src="ProjectNameQuery.js"></script>
<script type="text/javascript">
	
	
</script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:groupBox title="查询条件">
	<table align="left" width="98%" >
	<odin:tabLayOut/>
	<tr>
		<odin:select property="ake003" label="类型" codeType="AKE003" size="20"/>
		<odin:textEdit property="ake001" label="中心编码"  size="20"/>
		<odin:textEdit property="ake002" label="中心名称" size="20"/>
	
	</tr>
	<tr>
		<odin:textEdit property="eke039" label="拼音简码"  size="20"/>
		<odin:textEdit  property="aka061" label="商品名"  size="20"/>
		<odin:dateEdit property="aae030" label="有效时间"  size="20" onkeydown="doTab(this)" value="sysdate" /> 
		<odin:hidden property="akc021"/>
		<odin:hidden property="flag"/>
	</tr>
	</table>
</odin:groupBox>


<odin:gridSelectColJs name="ake003" codeType="AKE003"/>
<odin:grid property="queryList" title="查询结果" isFirstLoadData="false"   rowDbClick="doDbClick" autoFill="true" forceNoScroll="false" 
	width="720" height="360">
	<odin:gridJsonDataModel id="ake003" root="data" totalProperty="totalCount">
		<odin:gridDataCol name="ake003" />
		<odin:gridDataCol name="ake001" />
	  	<odin:gridDataCol name="ake002"/>
	  	<odin:gridDataCol name="aka061"/>
	  	<odin:gridDataCol name="aka074"/>
	  	<odin:gridDataCol name="eka018"/>
	  	<odin:gridDataCol name="aka057"/>
	  	<odin:gridDataCol name="aka040"/>
	  	<odin:gridDataCol name="eke001" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
		<odin:gridColumn  header="类型"  dataIndex="ake003" editor="select" codeType="AKE003" width="20"/>
		<odin:gridColumn  header="中心编码" dataIndex="ake001" width="40"/>
		<odin:gridColumn  header="中心名称" dataIndex="ake002" width="40"/>
		<odin:gridColumn  header="商品名" dataIndex="aka061" width="40"/>	
		<odin:gridColumn  header="招标规格" dataIndex="aka074"  width="20" />
		<odin:gridColumn  header="基本医疗自负分类" dataIndex="eka018" width="30" />
		<odin:gridColumn  header="基本医疗自负比例" dataIndex="aka057"  width="30" />
		<odin:gridColumn  header="招标剂型" dataIndex="aka040" width="20"  />
		<odin:gridColumn  header="生产厂家" dataIndex="eke001" isLast="true" width="20" />
		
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
	document.all.akc021.value = '<%=akc021%>';
	time();
});
</script>
</odin:base>
</body>
</html>

