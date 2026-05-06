<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>异地就医人员登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<script type="text/javascript" src="DiffMedPersonnalReg.js"></script>
<script type="text/javascript" src="getPersonnelInfosStub.js"></script>
<tags:ShortcutKey/>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<tags:BasicEmpInfo onPersonSelected="getPersonnelInfo" onPersonCleared=""/>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="C" alt="true"  fn="clear"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/diffmedpersonnalreg/SaveAction.do?method=save" method="post">
<odin:hidden property="aae030n"/> 
<odin:hidden property="aac001"/> 
<odin:hidden property="eac001"/> 
<odin:hidden property="aac003"/> 
<odin:hidden property="aae135"/> 
<odin:toolBar property="myToolBar1">
	<odin:separator />
	<odin:fill></odin:fill> 
	<odin:separator />
	<odin:buttonForToolBar text="增加" handler="openAddQuery" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eky011" codeType="EKY011" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eky012" codeType="EKY012" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eky013" codeType="EKY013" ></odin:gridSelectColJs>
<odin:editgrid property="kc70" topBarId="myToolBar1"  title="登记信息列表" width="780" height="350" beforeedit="doReady" afteredit="doEdit" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aaa"/>
  <odin:gridDataCol name="aaaaaa"/>
  <odin:gridDataCol name="ekz070"/>
  <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="aac001"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aac004"/>
  <odin:gridDataCol name="aae135"/>  
  <odin:gridDataCol name="eae020"/>
  <odin:gridDataCol name="aae030"/>
  <odin:gridDataCol name="aae031"/>
  <odin:gridDataCol name="aae100"/>
  <odin:gridDataCol name="eky011"/>
  <odin:gridDataCol name="eky012"/>
  <odin:gridDataCol name="eky013"/>
  <odin:gridDataCol name="aae013"/>
  <odin:gridDataCol name="aae011"/>
  <odin:gridDataCol name="aae036" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="操作" dataIndex="aaa" width="40" editor="text" edited="false" hidden="false"/>
  <odin:gridColumn  header="记录状态" dataIndex="aaaaaa" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="人员异地就医开通ID" dataIndex="ekz070" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="人员ID" dataIndex="aac001" width="80" edited="false" hidden="true"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="60" edited="false"/>
  <odin:gridColumn  header="性别"  dataIndex="aac004" width="60" editor="select" codeType="AAC004" edited="false" hidden="true"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="135" edited="false" />
  <odin:gridColumn  header="小险种" dataIndex="eae020" width="50" editor="select" codeType="EAE020" edited="false" hidden="true"/>
  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="75" edited="true" editor="date" format="Y-m-d" hidden="false" required="true"/>
  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="75" edited="true" editor="date" format="Y-m-d" hidden="false" renderer="gridEdit"/>
  <odin:gridColumn  header="有效标志" dataIndex="aae100" width="60" edited="true" editor="select" codeType="AAE100"/>
  <odin:gridColumn  header="市内开通标志" dataIndex="eky011" width="60" edited="true" editor="select" codeType="EKY011"/>
  <odin:gridColumn  header="市外省内开通标志" dataIndex="eky012" width="60" edited="true" editor="select" codeType="EKY012"/>
  <odin:gridColumn  header="省外开通标志" dataIndex="eky013" width="60" edited="true" editor="select" codeType="EKY013"/>
  <odin:gridColumn  header="备注"  dataIndex="aae013" width="100" edited="true" editor="text"/>
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="80" edited="false"/>
  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="140" editor="text" edited="false"  isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:hidden property="assistanceflag" value="0"/>
</odin:form>
<script>
	Ext.onReady(function(){
		var data=SysParam.opym;
		document.all.aae030n.value=data;
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

