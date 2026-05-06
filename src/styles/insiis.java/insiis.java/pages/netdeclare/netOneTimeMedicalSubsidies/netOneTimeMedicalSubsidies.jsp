<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员新参保申报审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />

<script type="text/javascript" src="netOneTimeMedicalSubsidies.js"></script>
<script type="text/javascript" src="getNET_AC51Stub.js"></script>

</head>
<body>
<odin:base>

	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
		<odin:textForToolBar text="业务输入区" />
		<odin:fill />
		<odin:opLogButtonForToolBar />
		<odin:buttonForToolBar text="审查" handler="check" />
		<odin:buttonForToolBar text="审核不通过(<u>V</S>)" handler="saveFail"
			iconCls="iconToolBarBtnSave" />
		<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)"
			handler="onSave" iconCls="iconToolBarBtnSave" />
	</odin:toolBar>
	
	<odin:form
		action="/com/insigma/siis/local/module/netdeclare/netOneTimeMedicalSubsidies/SaveAction.do?method=save"
		method="post">
		
		<table>
			<tr>
				<td height="2">&nbsp;</td>
			</tr>
		</table>
			
		<odin:hidden property="aaz001s_" />
		<odin:hidden property="grid2Str"/>
		<odin:hidden property="aaz001"/>
		<odin:hidden property="aac001"/>
		<odin:hidden property="rizhi"/>
		<odin:hidden property="flag"/>
		
		
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
				<odin:tabLayOut />
				<tr>
					<odin:dateEdit property="cae005_1" label="开始时间" />
					<odin:dateEdit property="cae005_2" label="结束时间" />
					<td><odin:button text="查询" handler="getNET_AC51Info" /></td>
				</tr>
			</table>
		
		<odin:gridSelectColJs name="ala040" codeType="ALA040"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aac502" codeType="AAC502"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aac503" codeType="AAC503"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aac202" codeType="AAC202"></odin:gridSelectColJs>	
		<odin:gridSelectColJs name="aae145" codeType="AKC265"></odin:gridSelectColJs>		
		<odin:toolBar property="myToolBar1">
 			<odin:fill></odin:fill>
 			<odin:separator />
 			<odin:buttonForToolBar text="确定单位"  handler="check" iconCls="iconToolBarBtnQuery" isLast="true"/>
		</odin:toolBar>
		<odin:editgrid property="grid2" title="申报单位"
			width="780" height="400" autoFill="false" url="/common/pageQueryAction.do?method=query" topBarId="myToolBar1">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name='check' />			<odin:gridDataCol name='cae001' />
			<odin:gridDataCol name='aab001' />
			<odin:gridDataCol name='aab004' />
			<odin:gridDataCol name='aac100' />
			<odin:gridDataCol name='aac001' />
			<odin:gridDataCol name='aac101' />
			<odin:gridDataCol name='aac102' />
			<odin:gridDataCol name='aac002' />
			<odin:gridDataCol name='eac001' />
			<odin:gridDataCol name='aac003' />
			<odin:gridDataCol name='aac004' />
			<odin:gridDataCol name='aae005' />
			<odin:gridDataCol name='alc011' />
			<odin:gridDataCol name='alc020' />
			<odin:gridDataCol name='alc022' />
			<odin:gridDataCol name='alc035' />
			<odin:gridDataCol name='alc034' />
			<odin:gridDataCol name='ala040' />
			<odin:gridDataCol name='aac502' />
			<odin:gridDataCol name='aac503' />
			<odin:gridDataCol name='aac202' />
			<odin:gridDataCol name='elc401' />
			<odin:gridDataCol name='aae145' />
			<odin:gridDataCol name='aae009' />
			<odin:gridDataCol name='eaz049' />
			<odin:gridDataCol name='aae010' />
			<odin:gridDataCol name='aae013' />
			<odin:gridDataCol name='flag' isLast='true'  />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridColumn header="selectall" width="30" dataIndex="check" 
				gridName="grid2" editor="checkbox" edited="true" />
			<odin:gridColumn header='流水号' dataIndex='cae001' width='80' hidden="true" editor='text' edited='false'  />
			<odin:gridColumn header='单位内码' dataIndex='aab001' width='80' hidden="true" editor='text' edited='false'  />
			<odin:gridColumn header='单位名称' dataIndex='aab004' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='' dataIndex='aac001' width='80' editor='text' hidden="true" edited='false'  />
			<odin:gridColumn header='经办人' dataIndex='aac100' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='经办人联系电话' dataIndex='aac101' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='操作日期' dataIndex='aac102' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='身份证' dataIndex='aac002' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='社保编号' dataIndex='eac001' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='姓名' dataIndex='aac003' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='性别' dataIndex='aac004' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='联系电话' dataIndex='aae005' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='工伤认定编号' dataIndex='alc011' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='工伤发生时间' dataIndex='alc020' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='工伤部位' dataIndex='alc022' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='劳动能力鉴定结论书编号' dataIndex='alc035' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='鉴定时间' dataIndex='alc034' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='伤残等级' dataIndex='ala040' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='是否已领取一次性伤残就业补助金' dataIndex='aac502' width='80' editor='text' edited='false' editor="select" codeType='AAC502' />
			<odin:gridColumn header='是否个人意愿离职' dataIndex='aac503' width='80' editor='text' edited='false' editor="select" codeType='AAC503' />
			<odin:gridColumn header='社会保险是否已停保' dataIndex='aac202' width='80' editor='text' edited='false' editor="select" codeType='AAC202' />
			<odin:gridColumn header='解除或终止劳动关系时间（社保停保时间）' dataIndex='elc401' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='支付方式' dataIndex='aae145' width='80' editor='text' edited='false' editor="select" codeType='AKC265' />
			<odin:gridColumn header='开户名' dataIndex='aae009' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='开户行' dataIndex='eaz049' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='银行名称' dataIndex='aae010' width='80' editor='text' edited='false'  />
			<odin:gridColumn header='备注' dataIndex='aae013' width='80' editor='text' edited='true' isLast="true" />			
			</odin:gridColumnModel>
			<odin:gridJsonData>
        {data:[]}
		</odin:gridJsonData>
		</odin:editgrid>


		
		
	</odin:form>

</odin:base>
</body>
</html>
		

