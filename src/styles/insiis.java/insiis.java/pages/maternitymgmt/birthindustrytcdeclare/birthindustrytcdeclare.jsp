<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>行业统筹单位生育基数申报审核</title>
<odin:head />
<odin:MDParam></odin:MDParam>
<tags:SysParam />
<script type="text/javascript" src="birthindustrytcdeclare.js"></script>
<script type="text/javascript" src="getPersonAlterInfoStub.js"></script>

</head>
<body>
<odin:base>
		
		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="业务输入区"/>
			<odin:fill/>
			<odin:opLogButtonForToolBar/>
			<odin:buttonForToolBar  text="清空" handler="clear" />
			<odin:buttonForToolBar  text="审核不通过(<u>V</S>)" handler="saveFail" iconCls="iconToolBarBtnSave" />
			<odin:buttonForToolBar isLast="true" text="审核通过(<u>S</S>)" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
	<odin:form action="/com/insigma/siis/local/module/maternitymgmt/birthindustrytcdeclare/SaveAction.do?method=save" method="post">
	
	<table>
		<tr>
			<td height="30" >&nbsp;</td>
		</tr>
	</table>
	<odin:groupBox title="查询条件">
			<table width="100%" border="0" cellpadding="0" cellspacing="0">
		        <tr>
		        	<odin:hidden property="falg"/>
				    <odin:dateEdit  property="aae036" label="申报时间" />
				    <td> 
				    	<odin:button text="查询"  handler="getComAlterInfos"/>
				    </td>
		        </tr>
			</table>
		</odin:groupBox>

		<odin:editgrid property="grid1" autoFill="false" title="待审核列表"  width="785" height="400"  isFirstLoadData="true">
		<odin:gridJsonDataModel >
		     <odin:gridDataCol name="check" />
		     <odin:gridDataCol name="aae111" />
		 	 <odin:gridDataCol name="aae006" />
		  	<odin:gridDataCol name="aab004a"/>
		  	<odin:gridDataCol name="eae281"/>
		  	<odin:gridDataCol name="eae283"/>
		  	<odin:gridDataCol name="eac09001"/>
		  	<odin:gridDataCol name="aae18001"/>
		  	<odin:gridDataCol name="eac09002"/>
		  	<odin:gridDataCol name="aae18002"/>
		  	<odin:gridDataCol name="eac09003"/>
		  	<odin:gridDataCol name="aae18003"/>
		  	<odin:gridDataCol name="eac09004"/>
		  	<odin:gridDataCol name="aae18004"/>
		  	<odin:gridDataCol name="eac09005"/>
		  	<odin:gridDataCol name="aae18005"/>
		  	<odin:gridDataCol name="eac09006"/>
		  	<odin:gridDataCol name="aae18006"/>
		  	<odin:gridDataCol name="eac09007"/>
		  	<odin:gridDataCol name="aae18007"/>
		  	<odin:gridDataCol name="eac09008"/>
		  	<odin:gridDataCol name="aae18008"/>
		  	<odin:gridDataCol name="eac09009"/>
		  	<odin:gridDataCol name="aae18009"/>
		  	<odin:gridDataCol name="eac09010"/>
		  	<odin:gridDataCol name="aae18010"/>
		  	<odin:gridDataCol name="eac09011"/>
		  	<odin:gridDataCol name="aae18011"/>
		  	<odin:gridDataCol name="eac09012"/>
		  	<odin:gridDataCol name="aae036"/>
		  	<odin:gridDataCol name="aae18012"isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn header="selectall" width="30" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
		  <odin:gridColumn  header="单位社保编号" dataIndex="aae111" width="100" />
		  <odin:gridColumn  header="单位地址" dataIndex="aae006" width="100" />
		  	<odin:gridColumn  header="浙江政务网采集的单位名称" dataIndex="aab004a" width="160" />
		  	<odin:gridColumn  header="单位经办人姓名" dataIndex="eae281"  width="100"/>
		  	<odin:gridColumn  header="单位经办人联系电话" dataIndex="eae283"  width="140"/>
		  	<odin:gridColumn  header="2019年1月的总缴费人数" dataIndex="eac09001"  width="140" />
		  	<odin:gridColumn  header="2019年1月的总缴费基数" dataIndex="aae18001"  width="140" />
		  	<odin:gridColumn  header="2019年2月的总缴费人数" dataIndex="eac09002"  width="140" />
		  	<odin:gridColumn  header="2019年2月的总缴费基数" dataIndex="aae18002"  width="140" />
		  	<odin:gridColumn  header="2019年3月的总缴费人数" dataIndex="eac09003"  width="140" />
		  	<odin:gridColumn  header="2019年3月的总缴费基数" dataIndex="aae18003"  width="140" />
		  	<odin:gridColumn  header="2019年4月的总缴费人数" dataIndex="eac09004"  width="140" />
		  	<odin:gridColumn  header="2019年4月的总缴费基数" dataIndex="aae18004"  width="140" />
		  	<odin:gridColumn  header="2019年5月的总缴费人数" dataIndex="eac09005"  width="140" />
		  	<odin:gridColumn  header="2019年5月的总缴费基数" dataIndex="aae18005"  width="140" />
		  	<odin:gridColumn  header="2019年6月的总缴费人数" dataIndex="eac09006"  width="140" />
		  	<odin:gridColumn  header="2019年6月的总缴费基数" dataIndex="aae18006"  width="140" />
		  	<odin:gridColumn  header="2019年7月的总缴费人数" dataIndex="eac09007"  width="140" />
		  	<odin:gridColumn  header="2019年7月的总缴费基数" dataIndex="aae18007"  width="140" />
		  	<odin:gridColumn  header="2019年8月的总缴费人数" dataIndex="eac09008"  width="140" />
		  	<odin:gridColumn  header="2019年8月的总缴费基数" dataIndex="aae18008"  width="140" />
		  	<odin:gridColumn  header="2019年9月的总缴费人数" dataIndex="eac09009"  width="140" />
		  	<odin:gridColumn  header="2019年9月的总缴费基数" dataIndex="aae18009"  width="140" />
		  	<odin:gridColumn  header="2019年10月的总缴费人数" dataIndex="eac09010"  width="140" />
		  	<odin:gridColumn  header="2019年10月的总缴费基数" dataIndex="aae18010"  width="140" />
		  	<odin:gridColumn  header="2019年11月的总缴费人数" dataIndex="eac09011"  width="140" />
		  	<odin:gridColumn  header="2019年11月的总缴费基数" dataIndex="aae18011"  width="140" />
		  	<odin:gridColumn  header="2019年12月的总缴费人数" dataIndex="eac09012"  width="140" />
		  	<odin:gridColumn  header="2019年12月的总缴费基数" dataIndex="aae18012"  width="140"  />
		  	<odin:gridColumn  header="申报时间" dataIndex="aae036"  width="140" isLast="true" editor="date"/>
		  	
		 </odin:gridColumnModel>	
		<odin:gridJsonData>
			{data:[]}
		</odin:gridJsonData>		
		</odin:editgrid>
		
	</odin:form>
<script>
	Ext.onReady(function(){
	 var aae036 = "";
	 getPersonAlterInfo(aae036,getPersonAlterInfoSucc,null);
	});
</script>
</odin:base>
</body>
</html>


