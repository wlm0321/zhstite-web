<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<script type="text/javascript" src="retrieveArchiveStub.js"></script>
<script type="text/javascript" src="UnemploymentRegAlter.js"></script>
<script type="text/javascript" src="checkEjc001Stub.js"></script>
<script type="text/javascript" src="getEjc001Stub.js"></script>
<script type="text/javascript" src="checkEnjoyStub.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业登记变更</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
 <br><table><tr><td height="8"></td></tr></table>
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>  
<tags:BasicEmpInfo  onPersonSelected="retrieveArchiveInfo"/>
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/unemploymentregalter/SaveAction.do?method=save" method="post">


<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	  <odin:hidden property="aac001"/>
	  <odin:hidden property="aaz159"/>
	  <odin:hidden property="enjoy"/>
<table width="100%"> 
<tr>
  <td>	  
	  <odin:groupBox title="失业登记信息" width="750">
	  <table align="center" >  
	   <odin:tabLayOut/> 
        <tr>
        	<tags:BasicCorpInfoSimple  dispWidth="232" required="true"/>
        	<odin:textEdit property="eac053"  label="终止合同编号"/>
        </tr>	   
        <tr>
            <odin:select   property="ejc004" codeType="ejc004"   label="失业类型" required="true"/>
 			<odin:textEdit property="ejc001"  label="失业证号"  readonly="true" onchange="checkEjc001Info()" required="true"/> 	
 			<odin:numberEdit property="ajc092"  label="城镇工缴费月数" required="true"/>     			     
        </tr>
        <tr>  
        	<odin:select   property="ajc093"  codeType="ajc093" label="失业原因" required="true"/>            
        	<odin:dateEdit   property="ajc090"  label="失业时间"  onchange="ajc090Date(this)" required="true"/>
        	<odin:numberEdit property="ejc006"  label="农民工缴费月数" required="true"/> 	        	
        </tr>
        <tr>   	 
        	<odin:select property="eab036" label="所属镇/街道" codeType="EAB036" />
        	<odin:textEdit property="ajc059"  label="上次剩余月数" />  
			<odin:select property="ejc005"  label="失业登记状态" codeType="ejc005" required="true" onchange="ejc005Change"/>              	 
        </tr> 
        <tr>
				<odin:dateEdit property="eae007"  label="领取开始年月"  required="true" format="Ym"  onchange="eae008Change()"/>			
				<odin:dateEdit property="eae008" label="领取终止年月" required="true" format="Ym"  onchange="eae008Change()"/>			
				<odin:textEdit property="ajc097" label="合计领取月数" required="true"  onchange="eae008Change()"/>
			</tr> 
        <tr> 
            <odin:textEdit property="aae005"  label="联系电话"/>
        	<odin:textEdit property="aae007"  label="邮政编码" /> 
        	<odin:textEdit property="aae006"  label="联系地址" />       	  
        </tr>
        <tr>
        	<odin:select property="ejc013" codeType="ejc013" label="审批意见" required="true"/>	
        	<odin:select property="aae116" codeType="aae116" label="发放状态" required="true"/>
        	<odin:textEdit property="aae013"  label="备注"  ></odin:textEdit>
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
<tags:SysCalControl/>

