<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医保账户批量调整</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript" src="checkPersonBatchInsureStub.js"></script>
<script type="text/javascript" src="unitsmedadjustapply.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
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

<odin:form action="/com/insigma/siis/local/module/accoutmgmt/medaccountadjust/UnitsAccountSaveAction.do?method=UnitsAccountSave" method="post">
<table width="100%">

    <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <姓名> <身份证>)">
				<table border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				       <td><input type="file" id="upfile" name="upfile" size="70"  onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
  </tr>       
</table>

<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:editgrid property="ac01"  title="调整人员列表(特殊标志 20:统帐二 24:统帐一 )"  autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="aac001" />
   <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />   
  <odin:gridDataCol name="ezd001" />  
  <odin:gridDataCol name="aae023" type="String"/>  
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"  dataIndex="check" gridName="ac01" width="50" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50" hidden="true"/>
  <odin:gridColumn  header="人员ID" hidden="true" dataIndex="aac001" width="50" edited="false"/>
  <odin:gridColumn  header="人员编码" hidden="false" dataIndex="eac001" width="80" edited="false"/>
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="60" edited="false"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="120" edited="false"/>
  <odin:gridColumn  header="统帐标记" dataIndex="ezd001" width="60" editor="select" codeType="EZD001" edited="false" />
  <odin:gridColumn  header="调整个人账户金额" width="80"  dataIndex="aae023" edited="false"/>
  <odin:gridColumn  header="备注" dataIndex="text"  width="150" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="400" edited="false"/>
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
	
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

