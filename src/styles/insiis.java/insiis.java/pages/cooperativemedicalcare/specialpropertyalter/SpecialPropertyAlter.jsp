<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特殊属性维护</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>

<script type="text/javascript" src="SpecialPropertyAlter.js"></script>
<script type="text/javascript" src="getACN2Stub.js"></script>
<script type="text/javascript" src="opinionExistsAc45Stub.js"></script>


<tags:ShortcutKey />
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
<!--	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	-->
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonInfo" onPersonCleared=""/>
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/specialpropertyalter/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<!--<odin:hidden property="aaz001"/> 单位ID -->
<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044"/><!-- 单位名称 -->
<odin:hidden property="eac061s"/><!-- 暂停年月 -->
<odin:hidden property="aae145"/><!-- 支付方式 -->
<odin:hidden property="aae035"/>

<odin:groupBox title="属性修改">
		<table border="0" id="aa" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			  <tr>
			  		<odin:select property="eac1331" label="低保类型" codeType="EAC133" filter = "aaa102 != '03'" value="00" onchange="mianzhengcheck()" ></odin:select>
			  		<odin:select property="eac1341" label="残疾人" codeType="EAC134" value="01" onchange="mianzhengcheck()"></odin:select>
			  		<odin:select property="eac4011" label="特困人员" codeType="EAC401" value="0" onchange="mianzhengcheck()"></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac1351" label="优抚" codeType="EAC135" value="01" size="35%"></odin:select>
			  		<odin:select property="eac1661" label="计生特殊家庭" codeType="EAC166" value="01" size="35%" onchange="mianzhengcheck"></odin:select>
			  		<odin:select property="aaz289" label="缴费档次" value='2501' codeType="AAZ289" filter="aaa102 in ('2501','2502','2503','2504','2505') " onchange="checkaaz289()"></odin:select>
			  		<odin:hidden property="aaz2891"/>
			  </tr>
		</table>
</odin:groupBox>

<odin:groupBox title="基本信息">
		<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			  <tr>
			  		<odin:textEdit property="eaz088" label="户号" readonly="true"></odin:textEdit>
			  		 <odin:textEdit property="eac138" label="户主姓名" readonly="true"/>		     
				 <odin:textEdit property="eac137" label="户主身份证号码" readonly="true"/>	
			  </tr>
			  <tr>
			  		<odin:textEdit property="aac003" label="姓名" readonly="true" ></odin:textEdit>
			  		<odin:textEdit property="aae135" label="身份证" readonly="true" ></odin:textEdit>
			  		<odin:select property="aaa156" label="与户主关系" codeType="AAA156"  readonly="true"></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac133" label="低保类型" codeType="EAC133" readonly="true"></odin:select>
			  		<odin:select property="eac134" label="残疾人" codeType="EAC134" readonly="true"></odin:select>
			  		<odin:select property="eac135" label="优抚" codeType="EAC135" readonly="true"></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac166" label="计生特殊家庭" codeType="EAC166" ></odin:select>
			  		<odin:select property="eac401" label="特困人员" codeType="EAC401" ></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac130" label="乡镇/街道" codeType="EAC130"  readonly="true" editor="false" onchange="getEac131();"></odin:select>
			  		<odin:select property="eac131" label="村/社区" codeType="EAC131"  readonly="true" editor="false"></odin:select>
			  		<odin:textEdit property="eac132" label="组" readonly="true"></odin:textEdit>
			  </tr>
			  <tr>
			  		<odin:select property="eaz079" label="户别（户籍）" codeType="EAZ079" readonly="true"></odin:select>
			  		<odin:numberEdit property="aae005" label="电话"  readonly="true"></odin:numberEdit>
<!--			  		<odin:select property="eac136" label="不参加合保的原因" codeType="EAC136" readonly="true"></odin:select>-->
			  </tr>
			  <tr>
			  		<odin:textEdit property="aae006" label="地址" colspan="4" size="" readonly="true"></odin:textEdit>
			  </tr>
			  <tr>
			  		<odin:textEdit property="aae013" label="备注" colspan="4" size="" readonly="true"></odin:textEdit>
			  </tr>
		</table>
</odin:groupBox>
</odin:form>
<script>
Ext.onReady(function(){
		//time();
<!--		var filter = "aaa102 != '03'";-->
<!--		odin.loadDataForSelectStore("eac1331","EAC133",null,filter,null);-->
<!--		odin.setSelectValue("eac1331",'00');-->
<!--		odin.setSelectValue("eac1341",'01');-->
<!--		odin.setSelectValue("eac1351",'01');-->
<!--		odin.setSelectValue("eac1661",'01');-->
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

