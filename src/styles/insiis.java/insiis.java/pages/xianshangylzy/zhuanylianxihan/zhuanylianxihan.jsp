<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<meta http-equiv="Pragma" content="no-cache">
<title>Insert title here</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<script type="text/javascript" src="zhuanylianxihan.js"></script>
	<script type="text/javascript" src="getSIInfoStub.js"></script>
	<script type="text/javascript" src="get7102aaz308Stub.js"></script>
	<script type="text/javascript" src="queryInfoByAGA001Stub.js"></script>
	<script type="text/javascript">
		var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
	</script>
	<tags:ShortcutKey/>
	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
		<odin:buttonForToolBar  text="保存(<u>S</u>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
	</odin:toolBar>

	<table>
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
	</table>
	
	<tags:BasicEmpInfo onPersonSelected="checkPersonTransinState" onPersonCleared=""/>
	
	
	<odin:form action="/com/insigma/siis/local/module/xianshangylzy/ybzlsl/SaveAction.do?method=save" >
		<table width="100%" > 
			<tr>
			    <td>
				    <odin:groupBox title="查询条件"> 
				        <table>
					      <tr>
					         <td>
						        <odin:textEdit property="aga001"  label="权力事项流水号" />  
					         </td>	         
						  </tr>
					  </table>
				    </odin:groupBox>
				</td>
			</tr>
			<tr>
				<td><odin:groupBox title="转入信息">
					<table width="100%">
						<tr>
							<odin:select property="eac071" label="转移类型" codeType="EAC071" value="0" filter="(aaa102 in ('0','1','4','6'))" required="true" />
							<odin:textEdit property="aac077" label="对方社保机构名称" maxlength="100" />
							<odin:textEdit property="aae007" label="联系方式" maxlength="20" required="true" />
						</tr>
						<tr>
							<odin:select property="aae160" label="变动原因" required="true" codeType="AAE160" value="31" filter="aaa102 in('30','31')" />
							<odin:textEdit property="aae004" label="收件人" maxlength="25" value="转移" />							
						</tr>
						<tr>
							<odin:select property="aaa121" label="转入类别" required="true" codeType="AAA121" onchange="getSIMsg()" value='A20023' filter="aaa102 in ('A20025','A20023')" />
							<odin:textEdit property="aae013" label="备注(原参保地手册号)" maxlength="100" colspan="6" size="" />
						</tr>
						
						<tr>
							<odin:hidden property="aac079"/> <!-- 邮政编码默认000000 -->
							<!-- 补充隐藏字段 -->
							<odin:hidden property="eac073"/>
						  	<odin:hidden property="aac080"/>
						  	<odin:hidden property="aac078"/>  
						    <odin:hidden property="aac001"/> <!-- 人员编码 -->
						    <odin:hidden property="aac003"/> <!-- 人员姓名 -->
						    <odin:hidden property="eac001"/>
						    <odin:hidden property="aaz159"/>
						    <odin:hidden property="aae135"/> <!-- 身份证号码 -->
						    <odin:hidden property="ead137"/>
						    <odin:hidden property="aaa027_1"/>
						    <odin:hidden property="saveflag"/>
						    <odin:hidden property="saveflag1"/>
						    <odin:hidden property="flagcheck"/>
						    <odin:hidden property="aaz308_7102"/> <!-- 序号 -->
							<odin:hidden property="printNum"/> <!-- 打印序号 -->
						</tr>
					</table>
				</odin:groupBox></td>
				
			</tr>
			<tr>
			    <td>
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
				</td>
			</tr>
		</table>	
									  	
	</odin:form>
</odin:base>

<script>
	Ext.onReady(function(){
		document.all.saveflag.value="0";
		document.all.saveflag1.value="0";
	    document.all.aac001.value='<%=request.getParameter("aac001") != null ? request.getParameter("aac001") : ""%>';
	    document.all.aga001.value='<%=request.getParameter("aga001") != null ? request.getParameter("aga001") : ""%>';
	    var aac001 = document.all.aac001.value;
	    if(aac001 != "null" && aac001 != ""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }		    
	    query();
	});
</script> 


</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

