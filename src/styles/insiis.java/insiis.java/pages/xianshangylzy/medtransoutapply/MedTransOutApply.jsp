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
<script type="text/javascript" src="getTransinformationStub.js"></script>
<script type="text/javascript" src="medtransoutapply.js"></script>
<script type="text/javascript" src="computeMedAccountStub.js"></script>
<script type="text/javascript" src="checkPersonMedicalInsureStateStub.js"></script>
<script type="text/javascript" src="checkPersonIsMedicalTransferOrNotStub.js"></script>
<script type="text/javascript" src="getSIInfoStub.js"></script>
<script type="text/javascript" src="getzy7104Stub.js"></script>
<script type="text/javascript" src="qlsxcxStub.js"></script>
<script type="text/javascript" src="getaaz308Stub.js"></script>



</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" iconCls="iconToolBarBtnClearall" handler="clear"/>
	<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query" iconCls="iconToolBarBtnQuery"/>
    <odin:buttonForToolBar  text="计算金额(<u>J</u>)" iconCls="iconToolBarBtnCompute" handler="calculate"/>
	<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="checkPersonTransoutState" onPersonCleared=""/>


<odin:form action="/com/insigma/siis/local/module/xianshangylzy/medtransoutapply/SaveAction.do?method=save" >
	<odin:groupBox title="查询信息"> 
		   <table>
		      <tr>
		         <td>
		            <odin:textEdit property="qlsxbh"   label="权利事项" width="400"/>
		         </td>
		      </tr>
		   </table>
	</odin:groupBox>
	  <odin:groupBox title="账户信息">  
	      <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <tr>
			     <odin:textEdit property="aae019"  label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;本金"  readonly="true"/>
                 <odin:textEdit property="aae239"  label="&nbsp;&nbsp;&nbsp;利息"  readonly="true"/>
                 <odin:textEdit property="akc111"  label="医疗基金总额" required="true" readonly="true" maxlength="16"/>
			   </tr>
		  </table>	   	    
	  </odin:groupBox>
		<odin:groupBox title="转入信息"> 
		  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		       <odin:tabLayOut />
			   <tr>
			         <odin:select property="eac071"  label="转移类型" codeType="EAC071"  filter="aaa102>=2 and aaa102<=3" required="true" value="2"/>
			         <odin:textEdit property="aac077"   label="对方社保机构名称" maxlength="100" />
			         <odin:textEdit property="aac076"   label="对方社保机构地址" maxlength="100" />		     
			   </tr>
			   <tr>
			     	<odin:textEdit property="eac073"  label="对方开户名" required="true"  maxlength="100"/>
	                  <odin:textEdit property="aac080"  label="对方开户银行名称" required="true" />
	                  <odin:textEdit property="aac078"  label="对方银行帐号" required="true"  maxlength="40"/>
			   </tr>		   	   			   			   
			   <tr>
			   		<odin:textEdit property="aae005"  label="对方联系方式" required="true"  maxlength="40"/>
				     <odin:select property="aac013"  label="用工形式"  codeType="AAC013" readonly="true"/>
	                 <odin:select property="aae160"  label="变动原因" required="true" codeType="AAE160"  filter="aaa102 in('60','62')"/>
			   </tr>
			   <tr>		     
				     <odin:textEdit property="aae004"  label="收件人" maxlength="25"/>
				     <odin:textEdit property="aae013"  label="备注" maxlength="100" colspan="4" size=""/>
				     <odin:hidden property="aac079"/>
				     <odin:hidden property="aac001"/>
				     <odin:hidden property="aac003"/>
				     <odin:hidden property="eac001"/>
				     <odin:hidden property="aaz159"/>
				     <odin:hidden property="aaz001"/>
				     <odin:hidden property="aaz308_7104"/>
			   </tr>
		  </table>
	   </odin:groupBox>                    		
	   <odin:groupBox title="长三角转移附件"> 
				        <table>
					      <tr>
					         <td>
					            <a id="urlaaa" href="#" target="_blank" >长三角转移附件</a>
						        <odin:textEdit property="b1dz"  label="附件地址" width="400" />  
					         </td>
					         
						  </tr>
					  </table>
				    </odin:groupBox>
		</odin:form>
</odin:base>

<script>
	Ext.onReady(function(){
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    document.all.aaz308_7104.value='<%=request.getParameter("aaz308")%>';
	    
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }
	    document.all.qlsxbh.value='<%=request.getParameter("qlsxbh")%>';
	    var qlsxbh=document.all.qlsxbh.value;
	    if(qlsxbh!="null"&&qlsxbh!=""){
	    	query();
	    }else{
	    	document.all.qlsxbh.value="";
	    }
	    document.all.aae004.value="转移";
	    
	    
	});
</script> 

</body>
</html>

