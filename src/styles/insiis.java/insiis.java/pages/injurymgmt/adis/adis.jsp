<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>辅助器具费用发放</title>
<odin:head/>

<script type="text/javascript" src="adis.js"></script>
<script type="text/javascript" src="query1Stub.js"></script>
<script type="text/javascript" src="getMedicineByIdStub.js"></script>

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
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true"  fn="doCount"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>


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
	<odin:buttonForToolBar  text="计算(<U>C</U>)"  handler="doCount" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:form action="/com/insigma/siis/local/module/injurymgmt/adis/SaveAction.do?method=save" method="post">
<odin:hidden property="eaz134" /><!-- 单位ID -->
<odin:hidden property="akb020" />
<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="单位信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   	<tr>
		   	   <odin:select property="sakb020" codeType="akb020" hideTrigger="true"
		   	         minChars="2" url="/com/insigma/siis/local/module/common/search/AdisAction.do?method=adiss" 
		   	         displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl"
		   	          onchange="getInfo1" size="26" required="true" label="结算单位" colspan="2"></odin:select>
		   	   <odin:textEdit property="aae006" label="单位地址" colspan="2"></odin:textEdit>
		   	    <odin:textEdit property="aae004" label="联系人" colspan="2"></odin:textEdit>
		   	</tr>
		   	
				<tr> 
		   			<!--<odin:textEdit property="aae008" label="开户银行" onchange="aae010Change()" />-->
		   			<odin:select property="aae008" label="开户银行" codeType="aae008" size="24" />
		   			<odin:textEdit property="aae009" label="开户名" onchange="aae010Change()" />
		    		<odin:textEdit property="aae010" label="银行帐号" onchange="aae010Change()" />
		   		</tr><!--
		   		
		   		<tr>
		   			<odin:select property="alc077" codeType="alc077" label="报销原因"></odin:select>
		   			<odin:textEdit property="aae013" label="备注" colspan="6" width="428"/>
		   		</tr>
		   --></table>
		</odin:groupBox>
	</td>	   
</tr>		  
<odin:hidden property="elc054"/><!-- 是否交通事故 -->
<odin:hidden property="alc020"/><!-- 工伤发生时间 -->
<odin:hidden property="alc020s"/><!-- 工伤发生时间 -->
<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="alc021"/><!-- 工伤程度 -->
<odin:hidden property="alc040"/><!-- 工伤死亡时间 -->
<odin:hidden property="ala040"/><!-- 伤残等级 -->
<odin:hidden property="alc060"/><!-- 护理依赖等级 -->
<odin:hidden property="aaz127"/><!-- 工伤认定ID -->
<odin:hidden property="aaz001"/><!-- 工伤时所在单位 -->
<odin:hidden property="aab001"/><!-- 单位编码 -->
<odin:hidden property="aab004"/><!-- 单位名称 -->
<odin:hidden property="aae135"/><!-- 人员证件编码 -->
<odin:hidden property="aac003"/><!-- 人员姓名 -->
<odin:hidden property="aac006"/><!-- 出生日期 -->
<odin:hidden property="aac004"/><!-- 性别 -->
<odin:hidden property="alc034"/><!-- 伤残等级鉴定日期 -->
<odin:hidden property="alc022"/><!-- 伤残部位 -->
<odin:hidden property="rowId" /><!-- 行号 -->
<odin:hidden property="aaz159" /><!-- 人员参保关系ID -->
<odin:hidden property="ake002" />
<odin:hidden property="aaz231" /><!-- 社保目录ID -->
<odin:hidden property="aae031"/>
<tr>
	<td>
	   <odin:groupBox title="报销信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
		   		<tr>
		   			<odin:select property="alc077" codeType="alc077" label="报销原因" colspan="2" required="true"></odin:select>
		   			<odin:textEdit property="alc178" label="器具费用" colspan="2"></odin:textEdit>
		   			<odin:textEdit property="elc006" label="自费费用" colspan="2"></odin:textEdit>
		   		</tr>
		   		<tr>
		   		    <odin:textEdit property="elc007" label="报销费用" colspan="2"></odin:textEdit>	
		   			<odin:textEdit property="aae013" label="备注" colspan="6" width="428"/>
		   		</tr>
		   </table>
		</odin:groupBox>
	</td>	   
</tr>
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
		<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar" counting="true" grouping="true" groupCol="费用分组" width="784" height="250" title="费用明细信息" beforeedit="getRow" afteredit="queryExpItem1">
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
				<odin:gridDataCol name="akc401"></odin:gridDataCol>
				<odin:gridDataCol name="akc402"></odin:gridDataCol>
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
			<odin:gridColumn header="安装日期" dataIndex="akc401" width="80" edited="true" editor="text"/>
			<odin:gridColumn header="审核时间" dataIndex="akc402" width="80" edited="true" editor="text"/>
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
</table>
	
</odin:form>

</odin:base>
</body>
</html>
<tags:SysParam />

