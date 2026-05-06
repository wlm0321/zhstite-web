<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>罕见病登记备案</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Rare.js"></script>
<script type="text/javascript" src=""></script>

</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/civilmgmt/rare/SaveAction.do?method=save" method="post">
 <table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
  </table>
<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table width="100%">
  <tr>
     <td>
		<odin:groupBox title="基本信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>
			     <odin:select property="aab301" label="区" codeType="AAB301" filter=" aaa102 in('330402','330403','330411') "  required="true" editor="false" onchange="getEab009"></odin:select>
				 <odin:select property="eab009" label="镇/街道" codeType="EAB009" filter=" aaa102 not in('102','104','106','107','203') " editor="false" onchange="getEab030"></odin:select>
				 <odin:select property="eab030" label="村/社区" codeType="EAB030" editor="false"></odin:select>
			   </tr>
			   <tr>
			   	 <odin:textEdit property="hkm001" label="备案编号" required="true"/>		
			   	 <odin:select property="hkm002" label="参保险种" codeType="HKM002" required="true" />
			   	 <odin:textEdit property="aae005" label="联系电话" />		
			   </tr>
			   <tr>
                 <odin:textEdit property="aae006" label="详细地址" colspan="6" width="663"/>	
                 <odin:hidden property="aac001"/>			
                 <odin:hidden property="aac003"/>
                 <odin:hidden property="aae135"/>
			   </tr>
			   <tr>
				 <odin:textEdit property="aac042" label="监护人姓名" /> 
				 <odin:textEdit property="aac043" label="监护人身份证" /> 
			     <odin:select property="aka120" label="患者疾病" codeType="AKA035_HJ" required="true" /> 
			   </tr>
			   <tr>
				 <odin:select property="hkm003" label="家庭困难类型" codeType="HKM003"  required="true"/> 
				 <odin:select property="aaz107" required="true" label="诊断医院" data="['33010030001','浙医一院'],['330000101002','浙医二院'],['330000101003','邵逸夫医院'],['330000101006','省儿宝'],['330300100011','温医二院'],['330000101005','省人民医院']"></odin:select>
			   </tr>
			   <tr>
				 <odin:textEdit property="hkm004" label="登记备案意见" colspan="4" width="410"/>
			   		
			   </tr>
			   <tr>
			   		<odin:textEdit property="aae013" label="备注" colspan="6" width="663"/>	
			   		
			   </tr>
			</table>
		</odin:groupBox>
	    
     </td>
  </tr>
</table>
</odin:form>
</odin:base>
</body>
<script>
	Ext.onReady(function(){
	
	});
</script>
</html>


