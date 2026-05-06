<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<script type="text/javascript" src="Retireactivefeeorg.js"></script>
<script type="text/javascript" src="findOldageInfoStub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休人员活动费用登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/retireactivefeeorg/SaveAction.do?method=save" method="post">	
<tags:ShortcutKey/>
	   <table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
       </table>      
		<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" />			
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
<odin:groupBox title="单位信息">
			<td colspan="6">
							<table>
								<tr >								
							<tags:BasicCorpInfoSimple dispWidth="540"  required="true" /> 							 		 
								</tr>
							</table>
			</td>
		    		       		
			<table >				
				<tr>
					<odin:textEdit property="aae001" label="年度"  required="true" />
					<odin:select property="eib001" label="领取项目" codeType="eib001"  required="true"/>				
					<odin:dateEdit property="eib002" label="领取时间"  required="true" onchange="doChangeDate(this)"/>					 
				</tr>

				<tr>						
					<odin:textEdit property="eic009" label="领取人数"     required="true"/>					
					 
					<odin:textEdit property="eac046" label="金额总计"  required="true"  />
				</tr>
			     <tr>										
					<odin:textEdit property="aae133" label="领取人姓名"  required="true" /> 
					<odin:textEdit property="aae136" label="领取人证件号码"  required="true" />
					<odin:textEdit property="aae013" label="备注"/>
				</tr>
				 <tr>	
				 	<odin:textEdit property="aae009" label="账户名称"/>									
					<odin:select property="aae008" label="开户银行" codeType="AAE008"  /> 
					<odin:textEdit property="aae010" label="账号"  />
					
				</tr>					
			</table>
		</odin:groupBox>		
<script>
	Ext.onReady(function(){
			
			document.all.aae001.value=SysParam.pyym.toString().substring(0,4); //默认设置页面年度
	});	
</script>	
</odin:form>		
</odin:base>
</body>
</html>
<tags:SysParam />

