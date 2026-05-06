<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>土地流转转城乡居民养老</title>
<odin:head/>

<script type="text/javascript" src="LandtransToSuburbia.js"></script>
<script type="text/javascript" src="loadBasicInfoStub.js"></script>
<script type="text/javascript" src="calculateBenefitStub.js"></script>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>

<odin:form action="/com/insigma/siis/local/module/landtransmgmt/landtranstosuburbia/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared=""/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<U>C</U>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar text="计算(<U>J</U>)"  handler="compute" iconCls="iconToolBarBtnCompute"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>


<table width="98%" align="center">
<tr>
	<td>
	<odin:groupBox title="变动信息">
	<table width="98%" border="0" cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>
	    <tr>
				<odin:hidden property="aac001"/>
				<odin:hidden property="eac070"/>
				<odin:hidden property="aaz159"/>
				<odin:hidden property="aaz289_old"/>
				<odin:hidden property="aae041"/>	
	    </tr>
	    <tr>
	    		<tags:BasicCorpInfoSimple selectFailure="orgSearch"/>
	    </tr>
	    <tr>
	    		<odin:hidden property="eac059" value="7004"/>
	    		<odin:select property="eac060" label="变动类型" codeType="EAC060" required="true"></odin:select>
	    		<odin:dateEdit property="eac061" label="变动年月" format="Ym" required="true"></odin:dateEdit>
	    </tr>
	   	<tr>
      			<odin:textEdit property="aae013" label="备注" colspan="6" width="600"/>
   		</tr>    
	</table>
	</odin:groupBox>
	</td>
</tr>
</table>

<table width="98%" align="center">
<tr>
	<td>
	<odin:groupBox title="账户信息">
	<table width="98%" border="0" cellpadding="0" cellspacing="0">
		<odin:tabLayOut/>

	    <tr>
	    		<odin:textEdit property="aae019" label="本金" readonly="true"></odin:textEdit>
	    		<odin:textEdit property="aae239" label="利息" readonly="true"></odin:textEdit>
	    		<odin:textEdit property="eac046" label="总金额" readonly="true"></odin:textEdit>
	    </tr>	    
	</table>
	</odin:groupBox>
	</td>
</tr>
</table>

<table id="aaaa" style="display: none;" width="98%" align="center">
<tr>
	<td>
	<odin:groupBox title="退休信息">
	<table width="100%" border="0" cellpadding="0" cellspacing="0">
		<tr>
			<td colspan="2">
				<table>
					<tr>
						<odin:textEdit property="eaa007" label="待遇开始日期" readonly="true"></odin:textEdit>
						<odin:textEdit property="ezz001" label="扣发月数" readonly="true"></odin:textEdit>
						<odin:textEdit property="ezz002" label="扣减总金额" readonly="true"></odin:textEdit>
						
					</tr>
				</table>
			</td>
		</tr>
		<tr>
			<td width="350" align="left" valign="top">
				<div id="grid1"></div>
			</td>			
			<td  align="left" valign="top">
				<div id="grid2"></div>
			</td>
		</tr>
	</table>
	</odin:groupBox>
	</td>
</tr>
</table>
					<odin:grid property="grid1" applyTo="grid1" title="土地流转待遇信息" width="376" height="140" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="aaa036" />
						<odin:gridDataCol name="aaa037"/>
						<odin:gridDataCol name="aae019" isLast="true"/>
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>
					  	<odin:gridColumn header="项目代码" width="100" dataIndex="aaa036" />
					  	<odin:gridColumn header="项目名称" width="150" dataIndex="aaa037" />
					  	<odin:gridColumn header="金额" width="80" dataIndex="aae019" isLast="true" />
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
					        data:[]
					    }
					</odin:gridJsonData>		
					</odin:grid>
					
					<odin:grid property="grid2" applyTo="grid2" title="城乡居民养老待遇信息" width="376" height="140" autoFill="false">
					<odin:gridJsonDataModel>
						<odin:gridDataCol name="aaa036" />
						<odin:gridDataCol name="aaa037"/>
						<odin:gridDataCol name="aae019" isLast="true"/>
						
					</odin:gridJsonDataModel>
					<odin:gridColumnModel>
					  	<odin:gridRowNumColumn/>
					  	<odin:gridColumn header="项目代码" width="100" dataIndex="aaa036" />
					  	<odin:gridColumn header="项目名称" width="150" dataIndex="aaa037" />
					  	<odin:gridColumn header="金额" width="80" dataIndex="aae019" isLast="true"/>
					</odin:gridColumnModel>
					<odin:gridJsonData>
						{
					        data:[]
					    }
					</odin:gridJsonData>		
					</odin:grid>

	<script>
		Ext.onReady(function(){		
			odin.loadDataForSelectStore('eac060','EAC060',document.all.eac059.value,null);
			document.all.eab001.value = '4010020001';
			eab001Change();
		});
	</script>
</odin:form>
</odin:base>
</body>
</html>

<tags:SysCalControl/>

