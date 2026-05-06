<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>殡仪馆丧葬费支付</title>
<odin:head/>
<script type="text/javascript" src="FuneralPay.js"></script>


<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/funeralpay/SaveAction.do?method=save" method="post">

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aae140"/><!-- 险种类型 -->
<odin:hidden property="aae042"/><!-- 终止年月 -->
<tags:SysParam/>

<table width="98%" align="center">
  
		
   				
  <tr>
    <td>
     <odin:groupBox title="录入信息">
		<table align="center" width="100%"  cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
			<tr> 	
	 			<odin:textEdit property="aae135" label="身份证" required="true"/>	
	 			<odin:textEdit property="aac003" label="姓名" required="true"/>
	 			<odin:textEdit property="eac312" label="单据" required="true"></odin:textEdit>   					
		   </tr>
		   <tr> 	
	 			<odin:select property="aac004" label="性别" required="true"/>	
	 			<odin:numberEdit property="eac314" label="年龄" required="true"/>
	 			<odin:dateEdit property="eac157" label="死亡时间" required="true"/>			
		   </tr>
		   <tr> 	
	 			<odin:textEdit property="aac010" label="户籍" required="true"/>	
	 			<odin:numberEdit property="eac314" label="死亡原因" required="true"/>
	 			<odin:dateEdit property="eac322" label="火化时间" required="true"/>			
		   </tr>
		   <tr> 
		   		<odin:textEdit property="eac315" label="提供死亡证明单位" required="true"/>
	 			<odin:textEdit property="eac316" label="委托人姓名" required="true"/>			   					
		    	<odin:textEdit property="eac317" label="委托人身份证" required="true"/>	
		   </tr>
		    <tr> 
		   		<odin:select property="eae021" label="与死者关系" required="true"/>
	 			<odin:textEdit property="aae005" label="委托人联系电话" required="true"/>			   					
		    	<odin:select property="eac318" label="符合免费殡葬" required="true"/>	
		   </tr>
		   <tr>
		   		<odin:select property="eac319" label="重点救助对象" required="true"/>		
		   		<odin:textarea property="aae013" label="备注" colspan="4" ></odin:textarea>
		   </tr>
	   
		</table>
     </odin:groupBox>     
   </td>
  </tr>

</table>

</odin:form>


</odin:base>
</body>
</html>


