<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特殊人员录入</title>
<odin:head/>
<script type="text/javascript" src="ReEmployment.js"></script>
<script type="text/javascript" src="retrivePersonStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/reemployment/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:buttonForToolBar  text="查询(<U>Q</U>)"  handler="retrivePersonInfo" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<br><table><tr><td height="8"></td></tr></table>
<tags:SysParam/>
<odin:hidden property="gridAac001Data"/> 
<table>
<tr>
	<td><odin:textEdit property="aaz002" label="  业务期" required="true"/></td>
	<td><odin:dateEdit property="ejc007" label="录用时间" /></td>

</tr>
	</table>
	<table>
<tr>
	<td><odin:textEdit property="aab004" label="单位名称" width="400"/></td>
	<td><odin:textEdit property="aae013" label="备注"/></td>
</tr>
</table>

<odin:gridSelectColJs name="ejc004" codeType="EJC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ejc016" codeType="EJC016"></odin:gridSelectColJs>
<odin:editgrid property="gridItem"  title="待遇信息" width="770" autoFill="false" height="430">
<odin:gridDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="ejc004" />
  <odin:gridDataCol name="ejc001" />
  <odin:gridDataCol name="eae007" />
  <odin:gridDataCol name="eae008" />   
  <odin:gridDataCol name="ejc007" />
  <odin:gridDataCol name="eab036" />
  <odin:gridDataCol name="ajc097_1" />
  <odin:gridDataCol name="ajc097" />
  <odin:gridDataCol name="ajc059" />
  <odin:gridDataCol name="aaz001" />
  <odin:gridDataCol name="aaz159" />
  <odin:gridDataCol name="ejc016" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn width="30"/>
  <odin:gridColumn  header="selectall" gridName="gridItem"  dataIndex="check" width="30" edited="true" editor="checkbox" />
  <odin:gridColumn  header="" dataIndex="aac001" hidden="true"/>
  <odin:gridColumn  header="失业类型" dataIndex="ejc004" codeType="EJC004" edited="false" editor="select" width="80"/>
  <odin:gridColumn  header="失业证号" dataIndex="ejc001" width="80"/>
  <odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" width="80"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100"/>
  <odin:gridColumn  header="性别" dataIndex="aac004" hidden="true"/>
  <odin:gridColumn  header="领取开始年月" dataIndex="eae007" width="100"/>
  <odin:gridColumn  header="领取结束年月" dataIndex="eae008" width="100"/>
  <odin:gridColumn  header="申领日期" dataIndex="ejc007" width="80" />
   <odin:gridColumn  header="所属街道" dataIndex="eab036" width="80" />
   <odin:gridColumn  header="已领月数" dataIndex="ajc097_1" width="80" />
   <odin:gridColumn  header="享受月数" dataIndex="ajc097" width="80" />
   <odin:gridColumn  header="剩余月数" dataIndex="ajc059" width="80" />
   <odin:gridColumn  header="" dataIndex="aaz001" width="80"  hidden="true"/>
    <odin:gridColumn  header="" dataIndex="aaz159" width="80" hidden="true"/>  
   <odin:gridColumn  header="发放原因" dataIndex="ejc016"  editor ="select" codeType="EJC016"  edited="true" width="80" isLast="true"/>
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid> 
</odin:form> 
</odin:base>
</body>
</html>
<tags:SysCalControl/>

