<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤医疗费报销</title>
<style type="text/css">
.listname {
	font-family: "黑体", "宋体";
	font-size: 10px;
	font-weight: bold;
}

.upper {
	text-transform: uppercase;
}

.lower {
	text-transform: lowercase;
}
</style>
<odin:head />
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="MedFeeReimburse.js"></script>
<script type="text/javascript" src="getMedicineByIdStub.js"></script>
<script type="text/javascript" src="searchMedicineStub.js"></script>
<script type="text/javascript" src="getHospitalInfoByAkb020Stub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="loadCompanyInfoStub.js"></script>
<script type="text/javascript" src="checkArrearageStub.js"></script>
<script type="text/javascript" src="checkCollectIsSequentialStub.js"></script>
<script type="text/javascript" src="loadInjuryArrearageFlagStub.js"></script>
<script type="text/javascript" src="checkMedReiReg1Stub.js"></script>
<script type="text/javascript" src="compareStub.js"></script>
<script type="text/javascript" src="findDayStub.js"></script>
<script type="text/javascript" src="queryChangeStub.js"></script>
<script type="text/javascript" src="getKz09InfoStub.js"></script>
<script type="text/javascript" src="getBuzuBzStub.js"></script>
<script type="text/javascript" src="getPersonAccountStub.js"></script>
<script type="text/javascript" src="getBankAccStub.js"></script>
<script>
				
			 function openDiseaseInfoCommonQuery(){
			    var aac001=document.all.aac001.value;
  	            var aka130=document.all.aka130.value;
  	              var aae031=document.all.aae031.value;
					var rs=window.showModalDialog(contextPath+"/pages/common/openDiseaseInfoCommonQueryAction.do?b="+aka130+"&d="+aae031+"",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
					if(rs){
					odin.setSelectValue("saka120",rs.aka121);
					document.all.aka120.value=rs.aka121;
					document.all.jbbm.value=rs.aka120;
					}
			  }	
		      function qingKong()
			  {
			      odin.reset();     
			  }
			  <odin:gridJsonDataModel id="aaz231" root="data" totalProperty="totalCount">				  
				  <odin:gridDataCol name="aka020" />
				  <odin:gridDataCol name="ake002"/>
				  <odin:gridDataCol name="aka021"/>
				  <odin:gridDataCol name="aka074"/>
				  <odin:gridDataCol name="aka052"/>
				  <odin:gridDataCol name="aka068"/>	
				  <odin:gridDataCol name="ake003"/>
				  <odin:gridDataCol name="aka063"/>		
				  <odin:gridDataCol name="aka065"/>	 
				  <odin:gridDataCol name="aka070"/>	 
			      <odin:gridDataCol name="ake001"/>	 
				  <odin:gridDataCol name="aaz231" isLast="true"/>
			  </odin:gridJsonDataModel>
			  <odin:dataStore name="myDataStore" url="/com/insigma/siis/local/module/injurymgmt/medfeereimburse/SearchMedicineAction.do?method=searchMedicine" >
			  </odin:dataStore>
			  <odin:template name="medicineSearchCandidateTpl">
				'<tpl for="."><div class="search-item" style="width=500px">',
				'<p><span class="listname">{ake002}</span>,<span class="listsex">{aka070}</span>',
				'<span class="lista">{ake003}</span>,<span class="listb">{aka065}</span></p>',
				'</div></tpl>'
			  </odin:template> 
</script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
	<odin:keyMap property="testAddKey">
		<odin:keyMapItem key="W" alt="true" fn="odin.openOpLogList"></odin:keyMapItem>
		<odin:keyMapItem key="C" alt="true" fn="doCount"></odin:keyMapItem>
		<odin:keyMapItem key="D" alt="true" ctrl="true" fn="doDelete"></odin:keyMapItem>
		<odin:keyMapItem key="S" alt="true" fn="save" isLast="true"></odin:keyMapItem>
	</odin:keyMap>
	
		<table>
			<tr>
				<td height="26">&nbsp;</td>
			</tr>
		</table>
		<tags:BasicInjuryInfo onPersonSelected="doSelect" onPersonCleared="doReset" />

		<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
			<odin:textForToolBar text="业务输入区" />
			<odin:fill />
			<odin:opLogButtonForToolBar />
			<odin:buttonForToolBar text="计算(<U>C</U>)" handler="doCount" iconCls="iconToolBarBtnCompute" />
			<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
	<odin:form action="/com/insigma/siis/local/module/injurymgmt/medfeereimburse/SaveAction.do?method=save" method="post">
		<odin:hidden property="aac001" /><!-- 人员ID -->
		<odin:hidden property="aaz127" /><!-- 工伤认定ID -->
		<odin:hidden property="alc020" /><!-- 工伤发生时间 -->
		<odin:hidden property="alc020s" /><!-- 工伤发生时间 -->
		<odin:hidden property="alc019"/>
		<odin:hidden property="elc054"/><!-- 交通事故 -->
		<odin:hidden property="aaz001" /><!-- 工伤时所在单位 -->
		<odin:hidden property="aab001" /><!-- 单位编码 -->
		<odin:hidden property="aae044s" /><!-- 单位名称 -->
		<odin:hidden property="aae044" />
		<odin:hidden property="alc022" />
		<odin:hidden property="ake023" />
		<odin:hidden property="aaz159" /><!-- 人员参保关系ID -->
		<odin:hidden property="aka065" /><!-- 收费等级 -->
		<odin:hidden property="aaz231" /><!-- 社保目录ID -->
		<odin:hidden property="ake003" /><!-- 社保目录类别 -->
		<odin:hidden property="aka063" /><!-- 医疗发票项目类别 -->
		<odin:hidden property="aae135" /><!-- 人员证件编码 -->
		<odin:hidden property="aac003" /><!-- 人员姓名 -->
		<odin:hidden property="aaz107" /><!-- 医疗机构ID -->
		<odin:hidden property="rowId" /><!-- 行号 -->
		<odin:hidden property="aaz308" /><!-- 事件ID -->
		<odin:hidden property="aaz002" /><!-- 业务日志ID -->
		<odin:hidden property="akc021" />
		<odin:hidden property="eae020" /><!--医保小险种类型-->
		<odin:hidden property="eke052" />
		<odin:hidden property="ake002" />
		<odin:hidden property="aaz231" />
		<odin:hidden property="aaz267" />
		<odin:hidden property="prepayFlag" />
		<odin:hidden property="aaz217" />
		<odin:hidden property="aaz218" />
		<odin:hidden property="aka078" /><!-- 就诊方式 -->
		<odin:hidden property="aaz216" />
		<odin:hidden property="jbbm" />
		<odin:hidden property="aka120" />
		<odin:hidden property="akb020" />
		<odin:hidden property="baocun" />
		<odin:hidden property="jisuan" />
		<odin:hidden property="eke082" />
		<odin:hidden property="daying" />
		<odin:groupBox title="就诊信息">
			<table border="0" id="myform" align="center" width="96%" cellpadding="0" cellspacing="0">
				<tr>
					<odin:select property="aka130" codeType="aka130" filter="aaa102 in('41','42','43','47')" required="false" label="门诊报销类型"  size="10" onchange="aka130Change"/>
					<odin:select property="aka130s" codeType="aka130" filter="aaa102 in('44','45','46')" required="false" label="住院报销类型"  size="10" onchange="aka1301Change"/>
					<odin:textEdit property="eke009s" label="发票号" size="26" colspan="3"></odin:textEdit>
				   <td colspan="2">
             		<odin:button text="导入(<U>Q</U>)" handler ="query" />
             	   </td>
				</tr>
				<tr>
					<!--<odin:select property="ake023" codeType="ake023" label="就诊科室" size="11" />-->
					<odin:hidden property="aae030" value="9999-12-31"/>
					<odin:hidden property="aae031" value="9999-12-31"/>

					<odin:textEdit property="elc055" label="住院天数" size="13" required="true"/>
					<odin:select property="saka120" displayField="value" hideTrigger="true" minChars="2" onchange="getInfo" url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" editor="true" tpl="odin.showValueAndFilterCodeFtl" size="13" required="true" label="疾病名称"></odin:select>
					<odin:textEdit  property="gaoji" label="<a href=javascript:openDiseaseInfoCommonQuery();>高级</a>" width="0" />
				</tr>
				<tr>
					<odin:textEdit property="ake020" label="床位号" size="13" />
					<odin:textEdit property="ake008" label="发票张数" size="13" />
					<odin:textEdit property="akc190" label="就诊号" size="13" />
					<odin:select property="sakb020" codeType="akb020" hideTrigger="true" minChars="2" url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl" onchange="getInfo1" size="26" required="true" label="就诊医院"></odin:select>
					<odin:textEdit property="gaoji1" label="<a href=javascript:openHospitalInfoCommonQuery1();>高级</a>" width="0" />
				</tr>
				<tr>
					<odin:select property="elc073" codeType="elc073" label="是否异地转入" required="true" size="10" />
					<odin:select property="elc076S" codeType="elc076" label="康复人员转出" size="10" readonly="true" />
					<odin:select property="ekz013" codeType="ekz013" label="出院原因" size="10" />
					<odin:textEdit property="ake013" label="报销原因" size="31" colspan="3" />
				</tr>
				<tr>
					<odin:hidden property="elc301"/>
					<odin:hidden property="elc302"/>
					<odin:hidden property="elc096"/>
					<odin:hidden property="elc097"/>
				</tr>
				<tr>
					<odin:numberEdit property="elc090" label="住院伙食费"  decimalPrecision="2" size="13" />
					<odin:numberEdit property="elc094" label="途中补助费用" decimalPrecision="2" size="13" />
					<odin:numberEdit property="elc095" label="先行支付项"  size="10" colspan="2" />
				</tr>

				<tr>
					<odin:numberEdit property="elc020" label="门诊药品费用" readonly="true" decimalPrecision="2" size="13" />
					<odin:numberEdit property="elc021" label="门诊诊疗费用" readonly="true" decimalPrecision="2" size="13" />
					<odin:numberEdit property="alc178" label="门诊器具费用" readonly="true" decimalPrecision="2" size="13" />
					<odin:numberEdit property="elc059" label="门诊费用总额" readonly="true" size="31" colspan="3" />
				</tr>
				<tr>
					<odin:numberEdit property="elc056" label="住院药品费用" readonly="true" decimalPrecision="2" size="13" />
					<odin:numberEdit property="elc057" label="住院诊疗费用" readonly="true" decimalPrecision="2" size="13" />
					<odin:numberEdit property="elc058" label="住院器具费用" readonly="true" decimalPrecision="2" size="13" />
					<odin:numberEdit property="elc060" label="住院费用总额" readonly="true" size="31" colspan="3" />
				</tr>
				<tr>
					<odin:numberEdit property="elc004" label="医疗费用总额" readonly="true" size="13" decimalPrecision="2" />
					<odin:numberEdit property="elc005" label="门诊剔除费用" readonly="true" size="13" decimalPrecision="2"  />
					<odin:numberEdit property="elc006" label="住院剔除费用" readonly="true" size="13" decimalPrecision="2"  />
					<odin:numberEdit property="elc007" label="实际报销费用" readonly="true" size="31" colspan="8" />
				</tr>
				<tr>
					<odin:textEdit property="elc075" label="门诊鉴定费" size="13"></odin:textEdit>
					<odin:textEdit property="elc076" label="住院鉴定费" size="11"></odin:textEdit>
					<odin:textEdit property="eke009" label="发票号" size="65" colspan="6" />
				</tr>
			</table>
		</odin:groupBox>
		<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" onchange="aae145Change"/>
		   						<td>
		   							<odin:button handler="getBankAccount"  text="获取绑定账号"></odin:button>
		   						</td><td></td>
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   	 	</tr>
		   	 
		   	 	<tr>
		   			<td>
		   		 		<table id="bbb" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   						<odin:textEdit property="eac014"label="收款人姓名"></odin:textEdit>
		   						<odin:textEdit property="eac015" label="收款人地址" />
		   						<odin:numberEdit property="eac016" label="收款人邮编" maxlength="6"></odin:numberEdit>
		   					</tr>
		   				</table>
		   			</td>	
		   		</tr>
		   	
		   		<tr>
		   			<td>
		   		 		<table id="ccc" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>
		   	 	 			<tr>
		   	 	 				<odin:select property="eae021"label="与参保人关系" codeType="eae021" size="23" onchange="eae021Change"/>
		   						<odin:textEdit property="aae133" label="领取人姓名" />
		   						<odin:textEdit property="aae136" label="证件号码" />
		   					</tr>
		   				</table>	
		   			</td>	
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 	
		   			 		<tr>
		   						<odin:select property="aae008" label="发放银行"codeType="aae008" size="24" />
		   						<odin:textEdit property="aae010" label="银行帐号" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>	
		   				</table>
		   			</td>
		   		</tr>
		   		
		   		<tr>
		   			<td>	
		   		 		<table id="ddd" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   					<tr>
		   						<odin:textEdit property="eaz049" label="开户银行" onchange="aae010Change()" />
		   						<odin:textEdit property="aae009" label="开户名" onchange="aae010Change()" />
		   						<td></td><td></td>
		   					</tr>
		   				</table>
		   			</td>
		   		</tr>
		   	 
		   	</table>
		</odin:groupBox>

		<odin:gridSelectColJs name="aka020"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eke010" codeType="EKE010"></odin:gridSelectColJs>
		
		<tr>
	   <td>
		 <table id="eee" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		<odin:toolBar property="myToolBar">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加(<U>N</U>)" handler="click" iconCls="iconToolBarBtnAdd" />
			<odin:separator />
			<odin:buttonForToolBar text="删除(<U>D</U>)" handler="click1" iconCls="iconToolBarBtnRemove" isLast="true" />
		</odin:toolBar>
		<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar" counting="true" grouping="true" groupCol="费用分组" width="784" height="250" title="门诊费用明细信息" beforeedit="getRow" afteredit="queryExpItem1">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aka020" />
				<odin:gridDataCol name="ake001" />
				<odin:gridDataCol name="aka063" />
				<odin:gridDataCol name="aka074" />
				<odin:gridDataCol name="aka070" />
				<odin:gridDataCol name="aka052" />
				<odin:gridDataCol name="aka068" type="float" />
				<odin:gridDataCol name="akc226" type="float" />
				<odin:gridDataCol name="aae019" type="float" />
				<odin:gridDataCol name="aka069" type="float" />
				<odin:gridDataCol name="akc228" type="float" />
				<odin:gridDataCol name="aae013" type="float" />
				<odin:gridDataCol name="eke023" />
				<odin:gridDataCol name="eke024" />
				<odin:gridDataCol name="aaz231" />
				<odin:gridDataCol name="aka063" />
				<odin:gridDataCol name="aka065" />
				<odin:gridDataCol name="ake003" />
				<odin:gridDataCol name="eke010" />
				<odin:gridDataCol name="djxe" />
				<odin:gridDataCol name="ake007" />
				<odin:gridDataCol name="akc268" />
				<odin:gridDataCol name="eke022" />
				<odin:gridDataCol name="费用分组" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="选择" width="40" dataIndex="check" editor="checkbox" edited="true"/>  
		  	<odin:gridColumn header="目录名称" minChars="2" dataIndex="aka020" hideTrigger="true" onSelect="getMedicineById1" tpl="medicineSearchCandidateTpl" pageSize="5" store="myDataStore" displayField="ake002" editor="select" edited="true" upperOrLower="1" width="210"/>
		  	<odin:gridColumn  header="目录编码"  dataIndex="ake001"  width="60"/>
		  	<odin:gridColumn  header="收费类别"  dataIndex="aka063"  editor="select"  edited="false" codeType="aka063"  width="60"/> 
		 	<odin:gridColumn hidden="true" header="规格"  dataIndex="aka074" width="60"/>
			<odin:gridColumn  hidden="true" header="剂型"  dataIndex="aka070" width="60"/>
			<odin:gridColumn hidden="true" header="单位" dataIndex="aka052" width="60"/>
			<odin:gridEditColumn  header="单价" selectOnFocus="true" dataIndex="aka068" editor="number" width="60"/>
			<odin:gridEditColumn header="数量" selectOnFocus="true" dataIndex="akc226" editor="number" width="60"/>
			<odin:gridColumn header="金额"  countType="sum" editor="number" edited="false" dataIndex="aae019" width="60"/>
			<odin:gridColumn header="自负比例" dataIndex="aka069" width="60"/>
			<odin:gridEditColumn header="自负金额" dataIndex="akc228" editor="number" edited="true" countType="sum" width="60"/> 
			<odin:gridColumn header="备注" dataIndex="aae013" width="80"/>
	
		  <odin:gridColumn hidden="true" dataIndex="eke023"/>
		  <odin:gridColumn hidden="true" dataIndex="eke024"/>
		  <odin:gridColumn hidden="true" header="目录ID" dataIndex="aaz231"/>
		  <odin:gridColumn hidden="true" header="发票" dataIndex="aka063"/>
		  <odin:gridColumn hidden="true" header="收费等级" dataIndex="aka065"/>
		  <odin:gridColumn hidden="true" header="目录类别" dataIndex="ake003"/>
		  <odin:gridColumn hidden="true" header="限制标志" dataIndex="eke010" editor="select" codeType="EKE010" width="80"/>
		  <odin:gridColumn hidden="true" header="单价限额" dataIndex="djxe" width="80"/>
		  <odin:gridColumn hidden="true" header="费用发生日期" dataIndex="ake007" edited="true" editor="number" width="100"/>
		  <odin:gridColumn hidden="true" header="超限价自付金额" dataIndex="akc268"/>
		  <odin:gridColumn hidden="true" header="合计自负费用" dataIndex="eke022"/>
		  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
		</odin:gridColumnModel>
	<odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>
		</odin:editgrid>
</table>
</td>
</tr>

   <tr>
	   <td>
		 <table id="fff" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		<odin:toolBar property="myToolBar">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加(<U>N</U>)" handler="click3" iconCls="iconToolBarBtnAdd" />
			<odin:separator />
			<odin:buttonForToolBar text="删除(<U>D</U>)" handler="click2" iconCls="iconToolBarBtnRemove" isLast="true" />
		</odin:toolBar>
		<odin:editgrid property="grid2" autoFill="false" topBarId="myToolBar" counting="true" grouping="true" groupCol="费用分组" width="784" height="250" title="住院费用明细信息" beforeedit="getRow" afteredit="queryExpItem2">
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="check" />
				<odin:gridDataCol name="aka020" />
				<odin:gridDataCol name="ake001" />
				<odin:gridDataCol name="aka063" />
				<odin:gridDataCol name="aka074" />
				<odin:gridDataCol name="aka070" />
				<odin:gridDataCol name="aka052" />
				<odin:gridDataCol name="aka068" type="float" />
				<odin:gridDataCol name="akc226" type="float" />
				<odin:gridDataCol name="aae019" type="float" />
				<odin:gridDataCol name="aka069" type="float" />
				<odin:gridDataCol name="akc228" type="float" />
				<odin:gridDataCol name="aae013" type="float" />
				<odin:gridDataCol name="eke023" />
				<odin:gridDataCol name="eke024" />
				<odin:gridDataCol name="aaz231" />
				<odin:gridDataCol name="aka063" />
				<odin:gridDataCol name="aka065" />
				<odin:gridDataCol name="ake003" />
				<odin:gridDataCol name="eke010" />
				<odin:gridDataCol name="djxe" />
				<odin:gridDataCol name="ake007" />
				<odin:gridDataCol name="akc268" />
				<odin:gridDataCol name="eke022" />
				<odin:gridDataCol name="费用分组" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="选择" width="40" dataIndex="check" editor="checkbox" edited="true"/>  
		  	<odin:gridColumn header="目录名称" minChars="2" dataIndex="aka020" hideTrigger="true" onSelect="getMedicineById2" tpl="medicineSearchCandidateTpl" pageSize="5" store="myDataStore" displayField="ake002" editor="select" edited="true" upperOrLower="1" width="210"/>
		  	<odin:gridColumn  header="目录编码"  dataIndex="ake001"  width="60"/>
		  	<odin:gridColumn  header="收费类别"  dataIndex="aka063"  editor="select"  edited="false" codeType="aka063"  width="60"/> 
		 	<odin:gridColumn hidden="true" header="规格"  dataIndex="aka074" width="60"/>
			<odin:gridColumn  hidden="true" header="剂型"  dataIndex="aka070" width="60"/>
			<odin:gridColumn hidden="true" header="单位" dataIndex="aka052" width="60"/>
			<odin:gridEditColumn  header="单价" selectOnFocus="true" dataIndex="aka068" editor="number" width="60"/>
			<odin:gridEditColumn header="数量" selectOnFocus="true" dataIndex="akc226" editor="number" width="60"/>
			<odin:gridColumn header="金额"  countType="sum" editor="number" edited="false" dataIndex="aae019" width="60"/>
			<odin:gridColumn header="自负比例" dataIndex="aka069" width="60"/>
			<odin:gridEditColumn header="自负金额" dataIndex="akc228" editor="number" edited="true" countType="sum" width="60"/> 
			<odin:gridColumn header="备注" dataIndex="aae013" width="80"/>
	
		  <odin:gridColumn hidden="true" dataIndex="eke023"/>
		  <odin:gridColumn hidden="true" dataIndex="eke024"/>
		  <odin:gridColumn hidden="true" header="目录ID" dataIndex="aaz231"/>
		  <odin:gridColumn hidden="true" header="发票" dataIndex="aka063"/>
		  <odin:gridColumn hidden="true" header="收费等级" dataIndex="aka065"/>
		  <odin:gridColumn hidden="true" header="目录类别" dataIndex="ake003"/>
		  <odin:gridColumn hidden="true" header="限制标志" dataIndex="eke010" editor="select" codeType="EKE010" width="80"/>
		  <odin:gridColumn hidden="true" header="单价限额" dataIndex="djxe" width="80"/>
		  <odin:gridColumn hidden="true" header="费用发生日期" dataIndex="ake007" edited="true" editor="number" width="100"/>
		  <odin:gridColumn hidden="true" header="超限价自付金额" dataIndex="akc268"/>
		  <odin:gridColumn hidden="true" header="合计自负费用" dataIndex="eke022"/>
		  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
		</odin:gridColumnModel>
	<odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>
		</odin:editgrid>
</table>
</td>
</tr>

<tr>
	<td>
		 <table id="hsjt" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   <odin:tabLayOut/>
		<odin:toolBar property="myToolBar3">
			<odin:fill></odin:fill>
			<odin:buttonForToolBar text="增加(<U>N</U>)" handler="click4" iconCls="iconToolBarBtnAdd" />
			<odin:separator />
			<odin:buttonForToolBar text="删除(<U>D</U>)" handler="click5" iconCls="iconToolBarBtnRemove" isLast="true" />
		</odin:toolBar>
		<odin:gridSelectColJs name="elc300"  codeType="ELC300" ></odin:gridSelectColJs>
		<odin:editgrid property="grid3" autoFill="false" topBarId="myToolBar3"  width="784" height="250" title="伙食交通补助费用">
			<odin:gridJsonDataModel>
			    <odin:gridDataCol name="check" />
				<odin:gridDataCol name="elc300" />
				<odin:gridDataCol name="dm" />
				<odin:gridDataCol name="elc055" type="float"/>
				<odin:gridDataCol name="aae019" type="float" />
				<odin:gridDataCol name="aae013" isLast="true" />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="选择" width="40" dataIndex="check" editor="checkbox" edited="true"/>  
		  	<odin:gridColumn header="费用类型" width="200" dataIndex="elc300" edited="true" editor="select" codeType="ELC300"/>
		  	<odin:gridColumn header="对应类型"  dataIndex="dm" hidden="true" width="100" edited="true" editor="text"/>
			<odin:gridColumn header="天数"  dataIndex="elc055" width="100" edited="true" editor="text"/>
			<odin:gridColumn header="金额" dataIndex="aae019" width="100" edited="true" editor="number"/>
			<odin:gridColumn header="备注" dataIndex="aae013" width="120"  edited="true" editor="text" isLast="true"/>
	
		</odin:gridColumnModel>
	<odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>
		</odin:editgrid>
</table>
</td>
</tr>

	</odin:form>
<script>   
Ext.onReady(function(){
	document.getElementById("grid1").style.display="none"; 
	document.getElementById("grid2").style.display="none"; 
});
</script>
</odin:base>
</body>
</html>

