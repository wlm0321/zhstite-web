<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>民主评议结果录入</title>
<odin:head/>
<script type="text/javascript" src="DemocraticReview.js"></script>
<script type="text/javascript" src="checkPersonStub.js"></script>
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

<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>



<odin:form action="/com/insigma/siis/local/module/civilcheckmgmt/democraticreview/SaveAction.do?method=save" method="post">
<table width="98%" align="center" >      
<tr>

	<td>
	   <odin:groupBox title="民主评议意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				    <odin:hidden property="aac001"/>
				    <odin:textEdit property="aac003" label="姓名" required="true" readonly="true"/>
				    <odin:hidden property="aac004"/>
				    <odin:textEdit property="aae135" label="身份证" required="true" readonly="true"/>
				    <odin:textEdit property="aac006" label="出生年月" required="true" readonly="true"/>
				    <odin:hidden property="hkc001"/>
				</tr>
				<tr>
					<odin:select property="hkc173" label="与申报情况" editor="false" codeType="HKC173" value="1" required="true"/>
					<odin:select property="hkc174" label="民主评议" editor="false" codeType="HKC174" value="2" required="true"/>
					
				</tr>
				<tr>
					<odin:textEdit property="hkc170" label="记录人员" required="true"/>
					<odin:dateEdit property="hkc171" label="评议时间" required="true" onkeydown="doTab(this)" onblur="doTime(this)" onchange="doTime(this)"/>
				</tr>
				<tr>
					<odin:textarea property="hkc175" colspan="4" rows="2" cols="102" maxlength="500" label="参加评议人员&nbsp;<br/>(用逗号分隔人员)" required="true"/>
				</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
<tr>
	<td>
	   <odin:groupBox title="村/社区核查意见" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:dateEdit property="hkc185" label="公示开始时间" required="true"></odin:dateEdit>
					<odin:dateEdit property="hkc075" label="公示结束时间" required="true"></odin:dateEdit>
					<td>
					</td>
					<td>
					</td>
					<odin:hidden property="hkc076"/>
		   		</tr>
		   		<tr>
		   		    <odin:textarea property="hkc052" label="社区居委会&nbsp;&nbsp;<br/>(村民委员会)&nbsp;&nbsp;<br/>核查意见&nbsp;&nbsp;" colspan="6"  rows="4" required="true"></odin:textarea>
		   		</tr>
		   		<tr>
		   		     <odin:select property="hkc053" codeType="HKC053" label="核对结果" filter=" aaa102<>'2' " required="true"></odin:select>
		   			<odin:textEdit property="hkc078" label="经办人" required="true"></odin:textEdit>
		   			<odin:dateEdit property="hkc079" label="经办日期" required="true"></odin:dateEdit>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	    //MDParam = window.dialogArguments;
		document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
	        // doSelect(aac001);
			/*odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);*/
	    }else{
	    	alert("不存在人员编码！");
	    }
	});
</script>
</body>
</html>

