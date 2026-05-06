<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>流水号修改</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="LshChange.js"></script>
<script type="text/javascript" src="getDb04InfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:form action="/com/insigma/siis/local/module/fundcollection/lshchange/SaveAction.do?method=save" method="post">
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
			<odin:buttonForToolBar text="查询(<U>Q</U>)" handler="query"/>
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
		<odin:groupBox title="查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<tags:BasicCorpInfoSimple  dispWidth="500"/>
				</tr>
		    </table>		
		   <table width="100%" border="0" cellpadding="0" cellspacing="0">
				<tr>
				<odin:select property="aae140" label="险种类型" required="true" invalidText="险种类型不能为空"
						codeType="AAE140"/>
			    <odin:dateEdit property="aae002" label="业务期" required="true" format="Ym"/>
			    <td></td>
				</tr>
		    </table>	       
		</odin:groupBox>
		
		<odin:gridSelectColJs name="aae140" codeType="aae140"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab033" codeType="aab033"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab453" codeType="aab453"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaz289" codeType="AAZ289"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aab051" codeType="AAB051"></odin:gridSelectColJs>

		<odin:editgrid property="db04" title="地税返回数据信息" width="784" height="354"
			autoFill="false">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="id"/>
				<odin:gridDataCol name="ywlsh"/>
				<odin:gridDataCol name="dsqybm"/>
				<odin:gridDataCol name="aae140"/>
				<odin:gridDataCol name="aae002"/>
				<odin:gridDataCol name="yzje"/>
				<odin:gridDataCol name="flag" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择" width="40" dataIndex="check"
					editor="checkbox" edited="true"/>
				<odin:gridColumn id="yes" header="此表的流水号" width="100"
					dataIndex="id"  edited="false"  hidden="true"/>
				<odin:gridColumn header="社保业务流水号" width="100" dataIndex="ywlsh" edited="true" editor="text"/>
				<odin:gridColumn header="单位编码"  width="100" edited="false"
					dataIndex="dsqybm"/>
				<odin:gridColumn header="险种" width="100" dataIndex="aae140"
					  edited="false"/>
				<odin:gridColumn header="业务期" width="50" dataIndex="aae002" edited="false"/>
				<odin:gridColumn header="实缴金额" width="80" dataIndex="yzje" edited="false"/>
				<odin:gridColumn header="业务到账处理标志" width="80" dataIndex="flag"
					 isLast="true"   edited="false"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>
		</odin:editgrid>
		</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

