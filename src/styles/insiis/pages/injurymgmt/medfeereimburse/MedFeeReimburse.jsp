<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>工伤医疗费报销</title>
<odin:head/>


<script type="text/javascript" src="MedFeeReimburse.js"></script>
<script type="text/javascript" src="getMedicineByIdStub.js"></script>
<script type="text/javascript" src="searchMedicineStub.js"></script>
<script type="text/javascript" src="getHospitalInfoByAkb020Stub.js"></script>
<script type="text/javascript" src="getBankAccountInfoStub.js"></script>
<script type="text/javascript" src="getCounteractFeeStub.js"></script>
<script type="text/javascript" src="checkAlreadyConfirmStub.js"></script>
<script type="text/javascript" src="loadCompanyInfoStub.js"></script>
<script type="text/javascript" src="loadOneRecordStub.js"></script>
<script type="text/javascript" src="loadLastRecordStub.js"></script>
<script type="text/javascript" src="checkArrearageStub.js"></script>
<script type="text/javascript" src="checkCollectIsSequentialStub.js"></script>
<script type="text/javascript" src="loadInjuryArrearageFlagStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>


<script>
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

<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="Q" alt="true"  fn="doQuery"></odin:keyMapItem>
	<odin:keyMapItem key="N" alt="true"  fn="doAdd"></odin:keyMapItem>
	<odin:keyMapItem key="D" alt="true" ctrl="true" fn="doDelete"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/injurymgmt/medfeereimburse/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:BasicInjuryInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="修改(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="工伤医疗费报销基本信息" >
		   <table width="100%"  cellpadding="0" cellspacing="0" >
		   <odin:tabLayOut/>
		   <tr> 
		   	<odin:textIconEdit property="akb020" label="医疗机构编码" iconClick="openHospitalInfoCommonQuery" onchange="akb020Change()"/>
			<odin:textEdit property="aae044" label="医疗机构名称" required="true"/>
			<odin:dateEdit property="elc002" label="入院时间" required="true" onchange="elc002Change(this)" />
		   </tr>
		   <tr>
		   	<odin:dateEdit property="elc003" label="出院时间" required="true" onchange="elc003Change(this)" />
		   	<odin:numberEdit property="elc005" label="剔除费用" readonly="true" decimalPrecision="2" />
		   	<odin:numberEdit property="elc006" label="冲抵费用" readonly="true" decimalPrecision="2" />
		   </tr>
		   <tr>
		   	<odin:numberEdit property="elc020" label="药品费用" readonly="true" decimalPrecision="2" />
		   	<odin:numberEdit property="elc021" label="诊疗费用" readonly="true" decimalPrecision="2" />
		   	<odin:numberEdit property="alc178" label="器具费用" readonly="true" decimalPrecision="2" />
		   </tr>
		   <tr>
		   	<odin:numberEdit property="elc017" label="交通费" required="true" decimalPrecision="2" onchange="elc006Change()" />
		   	<odin:numberEdit property="elc018" label="住宿费" required="true" decimalPrecision="2" onchange="elc006Change()" />
		   	<odin:numberEdit property="elc019" label="伙食费" required="true" decimalPrecision="2" onchange="elc006Change()" />
		   </tr>
		   <tr>
		   	<odin:numberEdit property="elc004" label="医疗费用总额" readonly="true" decimalPrecision="2" />
		   	<odin:numberEdit property="elc007" label="实际报销费用" readonly="true" decimalPrecision="2" />
		   	<odin:textEdit property="ele003" label="发票号码" onchange="ele003Change()"/>
		   </tr>
		   <tr>	
		   	<odin:textEdit property="aae013" label="备注" colspan="4" size="78"/>
		   	<odin:textEdit property="ead184" label="序号"  readonly="true" />
		   </tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>

<tr>
	<td>		   
		<odin:groupBox title="支付信息" >
			<table width="100%"  cellpadding="0" cellspacing="0" >
	 		<odin:tabLayOut/>
	 			<tr>
	 		 		<td>
	 		 			<table cellpadding="0" cellspacing="0" width="100%">
		   			 	<odin:tabLayOut/>
		   			 		<tr>
		   						<odin:select property="aae145" label="支付方式" codeType="aae145" required="true" onchange="aae145Change"/>
		   						<td></td><td></td>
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
		   					<tr>
		   						<odin:select property="eae055" label="所在省" codeType="eae055" onchange="eae055Change" size="24"/>
		   						<odin:select property="eae056" label="所在市" codeType="eae056" size="24"/>
		   						<td></td><td></td>
		   					</tr>		
		   				</table>
		   			</td>
		   		</tr>
		   	 
		   	</table>
		</odin:groupBox>
	</td>
</tr>

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz127"/><!-- 工伤认定ID -->
<odin:hidden property="alc020"/><!-- 工伤发生时间 -->
<odin:hidden property="alc020s"/><!-- 工伤发生时间 -->
<odin:hidden property="aaz001"/><!-- 工伤时所在单位 -->
<odin:hidden property="eab001"/><!-- 单位编码 -->
<odin:hidden property="aae044s"/><!-- 单位名称 -->
<odin:hidden property="aaz159"/><!-- 人员参保关系ID -->
<odin:hidden property="aka065"/><!-- 收费等级 -->
<odin:hidden property="aaz231"/><!-- 社保目录ID -->
<odin:hidden property="ake003"/><!-- 社保目录类别 -->
<odin:hidden property="aka063"/><!-- 医疗发票项目类别 -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aaz107"/><!-- 医疗机构ID -->
<odin:hidden property="rowId"/><!-- 行号 -->
<odin:hidden property="aaz308"/><!-- 事件ID -->
<odin:hidden property="aaz002"/><!-- 业务日志ID -->

</table>


<table width="100%">
	<tr>
		<td width="540" align="left" valign="top">
			<div id="grid1"></div>
		</td>			
		<td align="left" valign="top">
			<div id="grid2"></div>
		</td>
	</tr>
</table>

<odin:gridSelectColJs name="aka020" codeType="aka020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka065" codeType="aka065" ></odin:gridSelectColJs>

<odin:toolBar property="myToolBar">
 		<odin:fill></odin:fill>	
 		<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar>
 		<odin:separator />
 		<odin:buttonForToolBar text="删除(<U>D</U>)" handler="doDelete" iconCls="iconToolBarBtnRemove"/>
 		<odin:separator />
 		<odin:buttonForToolBar text="增加(<U>N</U>)" handler="doAdd" isLast="true" iconCls="iconToolBarBtnAdd"/>
</odin:toolBar>

<odin:editgrid property="list" applyTo="grid1" topBarId="myToolBar" title="费用明细信息"  counting="true" grouping="true" groupCol="aaaa" autoFill="false"  height="400" width="540" afteredit="doEdit" beforeedit="doReady" sm="row">
	<odin:gridDataModel>
 			<odin:gridDataCol name="aka020" />
 			<odin:gridDataCol name="akc226" type="float" />
 			<odin:gridDataCol name="aae019" type="float" />
 			<odin:gridDataCol name="aka068" type="float" />
 			<odin:gridDataCol name="aaz231" />
 			<odin:gridDataCol name="ake003" />
 			<odin:gridDataCol name="aka063" />
 			<odin:gridDataCol name="ele001" />
 			<odin:gridDataCol name="ele002" />
 			<odin:gridDataCol name="aka065" />
			<odin:gridDataCol name="aaaa" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
		<odin:gridRowNumColumn/>	
 		<odin:gridColumn header="药品名称" minChars="2" dataIndex="aka020" hideTrigger="true" onSelect="getMedById"
	   		tpl="medicineSearchCandidateTpl" store="myDataStore" displayField="ake002"
	  	 	editor="select" edited="true" upperOrLower="1" width="160"/>
	  	<odin:gridColumn  header="数量" dataIndex="akc226" width="40" editor="number" decimalPrecision="0"/>
	  	<odin:gridColumn  header="金额" dataIndex="aae019" width="60" countType="sum" summaryRenderer="odin.defaultSumRender" editor="number" decimalPrecision="2"/>
 		<odin:gridColumn  header="价格" dataIndex="aka068" width="40" editor="number" edited="false" decimalPrecision="2"/> 
		<odin:gridColumn  hidden="true" header="社保目录ID" dataIndex="aaz231" width="70" />
		<odin:gridColumn  hidden="true" header="社保目录类别" dataIndex="ake003" width="70" />
		<odin:gridColumn  header="工伤费用" dataIndex="ele001" width="60" countType="sum" summaryRenderer="odin.defaultSumRender" editor="number" edited="false" decimalPrecision="2"/>
		<odin:gridColumn  header="自理费用" dataIndex="ele002" width="60" countType="sum" summaryRenderer="odin.defaultSumRender" editor="number" decimalPrecision="2" />
		<odin:gridColumn  header="等级" dataIndex="aka065" width="40" codeType="aka065" editor="select" edited="false" />
		<odin:gridColumn  header="发票" dataIndex="aka063" width="40"/>
		<odin:gridColumn  hidden="true" header="费用明细" dataIndex="aaaa" width="10" isLast="true"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
       		data:[]
   		}
	</odin:gridJsonData>		
</odin:editgrid>


<odin:toolBar property="myToolBar1">
 		<odin:fill></odin:fill>	
 		<odin:buttonForToolBar text=" "  isLast="true"/>
</odin:toolBar>

<odin:editgrid property="list1" applyTo="grid2" topBarId="myToolBar1" title="待遇冲抵项目" height="400" width="235" sm="row" >
	<odin:gridDataModel>
 			<odin:gridDataCol name="aaa036" />
 			<odin:gridDataCol name="aaa037" />
 			<odin:gridDataCol name="aae019" isLast="true"/>
	</odin:gridDataModel>
	<odin:gridColumnModel>
 			<odin:gridColumn header="待遇项目代码" width="70" dataIndex="aaa036" />
 			<odin:gridColumn header="待遇项目名称" dataIndex="aaa037"width="70" />  
 			<odin:gridColumn header="待遇金额" dataIndex="aae019" width="50" editor="number" decimalPrecision="2" isLast="true"/>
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


