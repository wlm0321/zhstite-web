<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>政务2.0通用待办事项列表</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>  
<odin:base>
<script type="text/javascript" src="taskzw20.js"></script>
<script type="text/javascript" src="getaac001Stub.js"></script>
<script type="text/javascript" src="getcailiaoStub.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
 <tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:separator />
	<odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:separator />
	<odin:buttonForToolBar  text="受理(<U>Q</U>)" handler="recept" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar  text="办结(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator isLast="true"/>
</odin:toolBar>
<table>
<tr>
	<td height="26" >&nbsp;</td>
</tr>
</table> 
<odin:form styleId="taskzw20Form" action="/com/insigma/siis/local/module/task/taskzw20/DoSaveAction.do?method=doSave" method="post">

<odin:groupBox title="查询信息"> 
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut /> 
   <tr>
      <odin:select property="mattercode"  label="事项名称" codeType="MATTERCODE" size = "30" filter=" aaa105 ='1' " />
      <odin:textEdit property="aae135"   label="证件号码" width="150"/>
      <odin:select property="bjzt" label="办件状态"  width="100" value = "0" data="['0','未受理'],['1','已受理'],['2','已办结'],['9','撤回']"/>
      <odin:select property="aab301"  label="统筹区" width="90" codeType="AAB301"  filter=" aaa102 in ('330402','330411','330499','330400') " />
   </tr> 
   <tr> 
     <odin:select property="eab009"  label="镇街道" width="120" codeType="EAB009"  filter=" aaa105 in ('330402','330411')  " />
   </tr> 
</table> 
</odin:groupBox>
<odin:groupBox title="办结选择"> 
<table>
 <tr>
  <td>
	<odin:select property="bjjg" label="办结结果"   size="18" data="['07','不予受理'],['09','作废办结'],['10','办结'] "/>
  </td>	 
 </tr> 
</table> 
</odin:groupBox> 
<odin:hidden property="flag"/>
<odin:hidden property="grid1Data"/>

<odin:gridSelectColJs name="mattercode" codeType="MATTERCODE" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="applyorigin" codeType="APPLYORIGIN" ></odin:gridSelectColJs>
<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill> 
		<odin:buttonForToolBar text="导出明细EXCEL" handler="expMyExcelMX" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
	</odin:toolBar>		
<odin:editgrid property="tasktable" title="待办事项信息" width="784" height="330" topBarId="myToolBar1" bbarId="pagetoolbar" 
pageSize="300" autoFill="false" rowDbClick="doDbClick"  url="/common/pageQueryAction.do?method=query" > 
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aab301" />
  <odin:gridDataCol name="applyorigin" />
  <odin:gridDataCol name="aae036" />
  <odin:gridDataCol name="bab074" />
  <odin:gridDataCol name="mattercode"/>
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aac002" />
  <odin:gridDataCol name="contacttelno" />
  <odin:gridDataCol name="aaz308" />
  <odin:gridDataCol name="projid"/> 
  <odin:gridDataCol name="bjzt"  />  
  <odin:gridDataCol name="nump"  />  
  <odin:gridDataCol name="projida" isLast="true"/>  
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="选择"  dataIndex="check"   editor="checkbox" width="30" edited="true"  />
  <odin:gridColumn  header="申报材料" width="60" dataIndex="projida" renderer="openToStop"  />
  <odin:gridColumn  header="跳转" width="45" dataIndex="nump" edited="false" renderer="tiaozhuan" align="center"/>
  <odin:gridColumn  header="统筹区" width="50" dataIndex="aab301"  editor="select"   edited="false" />
  <odin:gridColumn  header="申报来源" width="95" dataIndex="applyorigin"  editor="select"   edited="false" />
  <odin:gridColumn  header="镇街道" width="60" dataIndex="bab074"  edited="false" />
  <odin:gridColumn  header="办件申请日期" width="115" dataIndex="aae036" hidden="false"  editor="text"   edited="false" align="center"/>
  <odin:gridColumn  header="事项名称" width="195" dataIndex="mattercode"  editor="select" codeType="MATTERCODE"  edited="false" />
  <odin:gridColumn  header="姓名" width="45" dataIndex="aac003"   edited="false" align="center" />
  <odin:gridColumn  header="身份证号码" width="130" dataIndex="aac002" editor="text"  edited="true" align="center"/>
  <odin:gridColumn  header="联系方式" width="85" dataIndex="contacttelno"   edited="false" align="center" />
  <odin:gridColumn  header="id" width="60" dataIndex="aaz308"  editor="text" hidden="true"  edited="false" />
  <odin:gridColumn  header="统一办件编码" width="150" dataIndex="projid"  editor="text"  edited="true" align="center"/>  
  <odin:gridColumn  header="办件转态" width="60" dataIndex="bjzt"  editor="text"  hidden="true"  align="center" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
</odin:editgrid>
 
<odin:groupBox title="接口数据"> 
	<odin:textarea property="aae013"   rows="8" colspan="18" readonly="true" />
</odin:groupBox> 
<script>
	Ext.onReady(function(){
	    query();
	});
</script>
</odin:form>
</odin:base>

</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

