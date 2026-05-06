<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>合作医疗新参保</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body >
<odin:base>

<script type="text/javascript" src="newpeople.js"></script>
<script type="text/javascript" src="getACN2Stub.js"></script>
<script type="text/javascript" src="getJBdjcxStub.js"></script>
<script type="text/javascript" src="opinionHZYLStub.js"></script>
<script type="text/javascript" src="aac001_findStub.js"></script>
<script type="text/javascript" src="zhenAndCunByAaz001Stub.js"></script>
<script type="text/javascript" src="cheakEab026Stub.js"></script>
<script type="text/javascript" src="ybcbxyStub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>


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
<odin:form action="/com/insigma/siis/local/module/cooperativemedicalcare/singleinsured/SaveAction.do?method=save" method="post">
<odin:hidden property="aac001"/>
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<!--<odin:hidden property="aaz001"/> 单位ID -->
<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044"/><!-- 单位名称 -->
<odin:hidden property="eac061s"/><!-- 暂停年月 -->
<odin:hidden property="aae145"/><!-- 支付方式 -->
<odin:hidden property="aae035"/>
<odin:hidden property="eac001"/>
<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>			    		   			    		   
				</table>
</odin:groupBox>

<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <odin:select property="eac167" label="参保类型" codeType="EAC167" filter="aaa102 != '04'" required="true" onchange="changeEac168"></odin:select>
			  		  <odin:select property="eac168" label="参保原因" codeType="EAC168" filter="aaa102 != '30'" required="true" onchange="panduaneac168"></odin:select>
				   </tr>			    		   			    		   
				</table>
</odin:groupBox>

<odin:groupBox title="参保基本信息（户主信息和户号必须有一个必填）">
		<table border="0" id="myform1" align="right" width="100%"  cellpadding="0" cellspacing="0" >
			  <tr>
			  		<odin:textEdit property="eaz088" label="户号" ></odin:textEdit>
			  		 <odin:textEdit property="eac138" label="户主姓名"/>		    
					 <odin:textEdit property="eac137" label="户主身份证号码"/>	
			  </tr>
			  <tr>
			  		<odin:textEdit property="aac003" label="姓名" readonly="true" required="true"></odin:textEdit>
			  		<odin:textEdit property="aae135" label="身份证" readonly="true" required="true"></odin:textEdit>
			  		<odin:select property="aaa156" label="与户主关系" codeType="AAA156" ></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac133" label="低保类型" codeType="EAC133" readonly="true"></odin:select>
			  		<odin:select property="eac134" label="残疾人" codeType="EAC134" readonly="true"></odin:select>
			  		<odin:select property="eac135" label="优抚" codeType="EAC135" readonly="true"></odin:select>
			  </tr>
			  <tr>
			  		<odin:select property="eac130" label="乡镇/街道" codeType="EAC130" required="true" onchange="getEac131();"></odin:select>
			  		<odin:select property="eac131" label="村/社区" codeType="EAC131" required="true"></odin:select>
			  		<odin:textEdit property="eac132" label="组" ></odin:textEdit>
			  </tr>
			  <tr>
			  		<odin:select property="eaz079" label="户别（户籍）" codeType="EAZ079"></odin:select>
			  		<odin:numberEdit property="aae005" label="电话" ></odin:numberEdit>
			  </tr>
			  <tr>
			  		<odin:textEdit property="aae006" label="地址" colspan="4" size=""></odin:textEdit>
			  </tr>
			  <tr>
			  		<odin:textEdit property="aae013" label="备注" colspan="4" size=""></odin:textEdit>
			  </tr>
			  <tr>
	  			 	<odin:dateEdit property="aae035_str" label="变更日期" format="Ymd"  readonly="false" onchange="checkaae035()" />
	  			 	<odin:dateEdit property="systimes" label="操作日期" format="Y-m-d"  readonly="true"/>
	  			 	
	 		  </tr>
		</table> 
</odin:groupBox>
</odin:form>
<script>
Ext.onReady(function(){
		time();
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>

