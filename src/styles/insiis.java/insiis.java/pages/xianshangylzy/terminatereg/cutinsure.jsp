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
<script type="text/javascript" src="checkAac001Stub.js"></script>
<script type="text/javascript" src="getPersonnelShuXingStub.js"></script>
<script type="text/javascript" src="checkPersonCutStub.js"></script>
<script type="text/javascript" src="checkac20Stub.js"></script>
<script type="text/javascript" src="yltxcheckStub.js"></script>
<script type="text/javascript" src="checkac43Stub.js"></script>
<script type="text/javascript" src="cutinsure.js"></script>
<script type="text/javascript" src="getUnitsInfoStub.js"></script>
<script type="text/javascript" src="findPersonInsureInfoStub.js"></script>
<script type="text/javascript" src="findAab001Stub.js"></script>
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
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/terminatereg/SaveAction.do?method=save" method="post">
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="单位信息">
			<table border="0" id="myform1" align="left" width="100%"  cellpadding="0" cellspacing="0" >
			   <odin:tabLayOut/>
			   <tr>
			     <odin:select property="aab004" label="单位名称"  editor="false"  onchange="findInsureInfo()"/>  
			     <td>
			     </td>
			     <td>
			     </td>
			     <td>
			     </td>
			     <td>
			     </td>
			     	 <odin:hidden property="aaz001" />
			     	 <odin:hidden property="aab001" />
				 <odin:hidden property="eac001" />
				 <odin:hidden property="aac003" />
				 <odin:hidden property="aae035" />
				 <odin:hidden property="check" value="false"/>
			   </tr>	
			  </table>
		</odin:groupBox>		
     </td>
  </tr>
  <tr>
     <td>
		<odin:groupBox  title="变动信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr><td colspan="8">
			      <div align="left"><font color="red" style="font-weight:bold">(减少原因与失业保险金相关联,请按实际选择)</font></div>
			      </td>
			   </tr>
			   <tr>
			     <odin:select property="aac050" label="变动类型" codeType="AAC050"  required="true" editor="false"  filter="(aaa102 in('05','30'))"   required="true" 
	     onchange="filterAae160()" />  
				 <odin:select property="aae160" label="变动原因" codeType="AAE160" filter="aaa105='JY'" required="true"/>
				 <odin:dateEdit property="aae035_str" label="缴费截止日期"  required="true"  readonly="false" format="Ym" onchange="checkaae035()"/>
			   </tr>
			    <tr>
				<odin:select property="aab033" label="征收方式" required="true" editor="false" codeType="AAB033" value="2" onchange="getEaa035"></odin:select>
				<odin:select property="eaa035" label="缴费方式" codeType="EAA035"  readonly="true" required="true" value="1"></odin:select>		
			    <odin:hidden property="aac001" />
			    <td><odin:checkbox property="checked" label="是否允许退费" disabled="true" /></td>
			    
			   </tr>
			   <tr>
			    <odin:textEdit property="aae013" colspan="6" size="128" label="备注"/>  
			   </tr>	   	   		    		   
			</table>
		</odin:groupBox>		
     </td>
  </tr>
</table>

<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:editgrid property="ab02" title="险种信息" width="784" height="230"  autoFill="false">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check"/>
  <odin:gridDataCol name="aae140"/>
  <odin:gridDataCol name="aae030"/>   
  <odin:gridDataCol name="aic020"/>
  <odin:gridDataCol name="aaz157"/>
  <odin:gridDataCol name="aaz001"/>
    <odin:gridDataCol name="ezd001"/>
  <odin:gridDataCol name="aab033"/>
  <odin:gridDataCol name="aaz159"/>
   <odin:gridDataCol name="aac031"/>
  <odin:gridDataCol name="aaz289" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall"   dataIndex="check"  gridName="ab02" editor="checkbox" width="40" edited="true"  checkBoxClick="checkBoxClick"/>
  <odin:gridColumn  header="险种"  width="100" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
  <odin:gridColumn  header="参保时间" width="100" dataIndex="aae030" edited="false"/>
  <odin:gridColumn   header="特殊标志" width="90" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false"/>
  <odin:gridColumn  header="缴费基数" width="100"  dataIndex="aic020" edited="false"/>
  <odin:gridColumn  header="险种明细ID" width="100" hidden="true" dataIndex="aaz157" edited="false"/>
  <odin:gridColumn  header="人员参保关系ID" width="100" hidden="true" dataIndex="aaz159" edited="false"/>
  <odin:gridColumn  header="组织ID" width="80" dataIndex="aaz001" hidden="true" edited="false"/>
  <odin:gridColumn  header="征收方式" width="120" dataIndex="aab033"  editor="select" edited="false"/>
  <odin:gridColumn  header="个人缴费状态" width="120" dataIndex="aac031"  editor="select" edited="false" hidden="true"/>
  <odin:gridColumn  header="缴费比例" width="150" dataIndex="aaz289" editor="select" edited="false" isLast="true"/>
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
	 odin.setSelectValue("aac050","05");
	 var aae160;
	  odin.loadDataForSelectStore('aae160','AAE160',"JY",null);
	   //odin.setSelectValue("aae160","01");
	   time();
		 document.all.checked.checked=false;
	   	 document.all.checked.value="0";
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

