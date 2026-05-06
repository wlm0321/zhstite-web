<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>

<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>居保人员终止</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="jbinsuredend.js"></script>
<script type="text/javascript" src="findPersonInsureInfoEndStub.js" ></script>
<script type="text/javascript" src="findPersonJBBZStub.js"></script>
<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="findPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/jbinsuredend/SaveAction.do?method=Save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aac050" label="变动类型" codeType="AAC050"  required="true" editor="false"  filter="aaa102 ='34'"   required="true"  />  
				 <odin:select property="aae160" label="变动原因" codeType="AAE160"  filter="aaa105='34'"  required="true"/>
				 <odin:dateEdit property="aae035_str" label="缴费截止日期"  required="true"  readonly="false" onchange="checkaae035()" format="Ym" />
			   <odin:hidden property="eac001" />
			    <odin:hidden property="aac001" />
				 <odin:hidden property="aac003" />
				 <odin:hidden property="aae035" />
				 <odin:hidden property="check" value="false"/>
			   </tr>	   		    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
</table>

<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:editgrid property="ab02" title="险种信息" width="784" height="400"  autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aae140"/>
  <odin:gridDataCol name="aae030"/>   
  <odin:gridDataCol name="eac086"/>
  <odin:gridDataCol name="eac070"/>
  <odin:gridDataCol name="aaz159"/>
  <odin:gridDataCol name="aac008" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"   dataIndex="check"  gridName="ab02" editor="checkbox" width="40" edited="true" hidden ="true" />
  <odin:gridColumn  header="险种"  width="150" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
  <odin:gridColumn  header="参保时间" width="100" dataIndex="aae030" edited="false"/>
  <odin:gridColumn  header="人员参保关系ID" width="100" hidden="true" dataIndex="aaz159" edited="false"/>
  <odin:gridColumn  header="享受待遇状态" width="120" dataIndex="eac070"  editor="select" edited="false"/>
   <odin:gridColumn  header="是否建账" width="120" dataIndex="eac086"  editor="select" edited="false"/>
  <odin:gridColumn  header="个人参保状态" width="120" dataIndex="aac008"  editor="select" codeType="AAC008" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>			
</odin:editgrid>

</odin:form>
<script>
	Ext.onReady(function(){
	odin.setSelectValue("aac050","34");
	odin.setSelectValue("aae160","J5");
	time();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

