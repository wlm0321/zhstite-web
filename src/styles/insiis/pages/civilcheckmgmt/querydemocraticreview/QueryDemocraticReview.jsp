<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>街道需录入人员</title>
<odin:head/>
<script type="text/javascript" src="QueryDemocraticReview.js"></script>
<script type="text/javascript" src="takeHK25Stub.js"></script>

<odin:MDParam></odin:MDParam>

</head>
<body>
<odin:base>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar></odin:opLogButtonForToolBar>
	<odin:buttonForToolBar  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnQuery" isLast="true"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/civilcheckmgmt/querycheckinfo/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001" value="0"/>
<odin:hidden property="hkc001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae135"/>
</odin:form>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc142" codeType="HKC142" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="hkc602" codeType="HKC602" ></odin:gridSelectColJs>
<odin:editgrid property="grid2"  width="786" height="556" autoFill="false"  >
<odin:gridJsonDataModel>	
	  <odin:gridDataCol name="aaa"/>
	  <odin:gridDataCol name="aac001"/>
	  <odin:gridDataCol name="hkc001"/>
	  <odin:gridDataCol name="aac003"/>
	  <odin:gridDataCol name="aae135"/>
	  <odin:gridDataCol name="hkc142"/>
	  <odin:gridDataCol name="hkc142"/>
	  <odin:gridDataCol name="hkc602"/>
	  <odin:gridDataCol name="hkc051"/>
	  <odin:gridDataCol name="hkc037"/>
	  <odin:gridDataCol name="hkc052"/> 
	  <odin:gridDataCol name="hkc078"/>
	  <odin:gridDataCol name="hkc079" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn  header="操作"  width="100" dataIndex="aaa" edited="false" align="center"/>
  	  <odin:gridColumn  header="人员ID" width="80" hidden="true" edited="false" dataIndex="aac001" />
  	  <odin:gridColumn  header="业务ID" width="80" hidden="true" edited="false" dataIndex="hkc001" />
  	  <odin:gridColumn  header="姓名" width="69" edited="false" dataIndex="aac003" />
  	  <odin:gridColumn  header="身份证" width="70" edited="false" dataIndex="aae135" />
  	  <odin:gridColumn  header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
  	  <odin:gridColumn  header="核对类型" width="70" edited="false" hidden="true" codeType="HKC142"  editor="select" dataIndex="hkc142" />
  	  <odin:gridColumn  header="协查返回结果" width="70" edited="false" dataIndex="hkc602" codeType="HKC602" dataIndex="hkc602" editor="select"/>
  	  <odin:gridColumn  header="业务类型" width="70" edited="false" codeType="AAA121"  editor="select" dataIndex="aaa121" />
	  <odin:gridColumn  header="提交机构" width="70" edited="false" dataIndex="hkc037" />
	  <odin:gridColumn  header="核对意见"  width="230" dataIndex="hkc052" edited="false"/>
	  <odin:gridColumn  header="经办人"   width="60" dataIndex="hkc078" edited="false"  edited="false"/>
	  <odin:gridColumn  header="经办时间" width="80"   dataIndex="hkc079"  edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:base>

<script type="text/javascript">
	Ext.onReady(
		function(){
			doSelect();
		}
	);
</script>
</body>
</html>

