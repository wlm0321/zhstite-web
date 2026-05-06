<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>报销录入结算</title>
<style type="text/css">
	    .listname {
		font-family: "黑体", "宋体";
		font-size: 10px;
		font-weight: bold;
	}
	
.upper{
	text-transform: uppercase; 
}
.lower{
	text-transform:lowercase;
}
</style>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getInfoByTimeStub.js"></script>
<script type="text/javascript" src="doDiseaseStub.js"></script>
<script type="text/javascript" src="getAaz267KeyAndValueStub.js"></script>
<script type="text/javascript" src="getAka035KeyAndValueStub.js"></script>
<script type="text/javascript" src="checkMedReiReg1Stub.js"></script>
<script type="text/javascript" src="checkMedReiRegStub.js"></script>
<script type="text/javascript" src="findAcountInfoStub.js"></script>
<script type="text/javascript" src="saveMedExpInfStub.js"></script>
<script type="text/javascript" src="findPayListInfoStub.js"></script>
<script type="text/javascript" src="findRecListInfoStub.js"></script>
<script type="text/javascript" src="findRegInfoStub.js"></script>
<script type="text/javascript" src="checkPeopleStub.js"></script>
<script type="text/javascript" src="queryQualificationStub.js"></script>
<script type="text/javascript" src="getHospitalInfoByCodeStub.js"></script>
<script type="text/javascript" src="getMedicineByIdStub.js"></script>
<script type="text/javascript" src="ReimburseExpense.js"></script>
<script type="text/javascript" src="getKc20Stub.js"></script>
<script>
				
			 function openDiseaseInfoCommonQuery(){
					var rs=window.showModalDialog(contextPath+"/pages/common/openDiseaseInfoCommonQueryAction.do",null,"help:no;status:no;location:no;dialogWidth:50;dialogHeight:30");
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
				  <odin:gridDataCol name="aaz231" isLast="true"/>
			  </odin:gridJsonDataModel>
			  <odin:dataStore name="myDataStore" url="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/SearchMedicineAction.do?method=searchMedicine" >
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
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="计算(<U>C</U>)" handler="save"/>
	<odin:separator />
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="update1"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="update1"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicNbInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/reimburseexpense/Update2Action.do?method=update2" method="post">

<odin:groupBox title="就诊信息">
			<table border="0" id="myform" align="center" width="96%"  cellpadding="0" cellspacing="0">
			   <tr>	
			      <odin:select property="aka130" codeType="aka130"  required="true" label="报销类型" required="true" filter="aaa102 in('12','21','16','23','24','13','19','29')" size="12" onchange="filterAka078"/>
			      <odin:dateEdit property="aae030" label="开始时间" required="true" size="12" onkeydown="doTab1(this)" onchange="time(this)"/> 
			      <odin:dateEdit property="aae031" label="结束时间" required="true" size="12" onkeydown="doTab(this)" onchange="queryQualification1(this)"/>
			   	  <odin:select property="sakb020" hideTrigger="true" minChars="2" 
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl" onchange="getInfo1" size="30" required="true" label="医疗机构">		   
   				  </odin:select>
			   	  <odin:textEdit property="gaoji1" label="<a href=javascript:openHospitalInfoCommonQuery();>高级</a>" width="0" />					     		     		     
			   	        
			   </tr>
			   <tr>
			   	  <odin:select property="eke082" label="年龄标记" required="true" codeType="EKE082" size="12"/> 
			   	  <odin:select property="aaz267" label="申请单号" size="12" onchange="changeAaz267"/>			      
			   	  <odin:textEdit property="akc190" label="就诊号" size="15"/>
			   	  <odin:select property="saka120" displayField="value" minChars="2" onchange="getInfo" url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" editor="true" tpl="odin.showValueAndFilterCodeFtl" hideTrigger="true" size="30" required="true" label="疾病名称"></odin:select>
			   	  <odin:textEdit property="gaoji" label="<a href=javascript:openDiseaseInfoCommonQuery();>高级</a>" width="0" />	  		   	  
			   </tr>
			   <tr>	
			   	  <odin:textEdit property="ake008" label="发票张数" maxlength="4" size="15"/>	
			   	  <odin:select property="ekz013" codeType="ekz013" label="出院原因" size="12"/>
			   	  <odin:textEdit property="eke052" label="住院天数" readonly="true" size="15"/>	
			      <odin:select property="ake023" label="在院科室"  size="27"/>		     			    			     		    
			   </tr>
			   <tr>				   	
			      <odin:textEdit property="ake024" label="病情描述" size="15"/>  
			      <odin:textEdit property="akc021_s" label="待遇类别" readonly="true" size="15"/>				     		  			      
			      <td></td>
			      <td>
			      <table id="div_table" style="display:block">			   	 	
					<tr>
			      		 <td nowrap="nowrap" align="right"><odin:checkbox property="eke053" label="允许个帐支付" /></td>	
					</tr>
			   	  </table>
			   	  </td>
			   	  <odin:textEdit property="aae013" label="备注"  size="30"/>	
			      <odin:hidden property="ake020"/>
			      <odin:hidden property="aac001"/>
			      <odin:hidden property="aac003"/>
			      <odin:hidden property="aae135"/>
			      <odin:hidden property="rowId"/>
			      <odin:hidden property="ake002"/>
			      <odin:hidden property="aaz231"/>
			      <odin:hidden property="aaz107"/>
			      <odin:hidden property="prepayFlag"/>
			      <odin:hidden property="aaz217"/>
			      <odin:hidden property="aka078"/>
			      <odin:hidden property="aaz216"/>
			      <odin:hidden property="jbbm"/>
			      <odin:hidden property="aka120"/>
			      <odin:hidden property="akc021"/>	
			      <odin:hidden property="akb020"/>   
			      <odin:hidden property="baocun"/> 	
			      <odin:hidden property="daying"/>
			   </tr>
			</table>
</odin:groupBox>

<odin:gridSelectColJs name="aka020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eke010" codeType="EKE010"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="增加" handler="click" tooltip="增加行数据"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="删除" isLast="true" handler="click1" tooltip="删除行数据"></odin:buttonForToolBar>
</odin:toolBar>
<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar" counting="true" grouping="true" groupCol="费用分组" width="784" height="250" title="费用明细信息" beforeedit="getRow" afteredit="queryExpItem1">
	<odin:gridJsonDataModel>	
		  <odin:gridDataCol name="check"/>	 
		  <odin:gridDataCol name="aka020" />   
		  <odin:gridDataCol name="aka074"/>
		  <odin:gridDataCol name="aka052" />
		  <odin:gridDataCol name="ake007" />
		  <odin:gridDataCol name="aka068" type="float"/>
		  <odin:gridDataCol name="akc226" type="float" />
		  <odin:gridDataCol name="aae019" type="float" />
		  <odin:gridDataCol name="aka069" type="float" />
		  <odin:gridDataCol name="zfbl" type="float"/>
		  <odin:gridDataCol name="zffy" type="float" />
		  <odin:gridDataCol name="jkzfbl" type="float" />
		  <odin:gridDataCol name="jkzffy" type="float" />
		  <odin:gridDataCol name="akc268" type="float" />
		  <odin:gridDataCol name="aka070" />
		  <odin:gridDataCol name="eke022" />
		  <odin:gridDataCol name="eke023" />
		  <odin:gridDataCol name="eke024" />
		  <odin:gridDataCol name="aaz231" />
		  <odin:gridDataCol name="aka063" />
		  <odin:gridDataCol name="aka065" />
		  <odin:gridDataCol name="ake003" />
		  <odin:gridDataCol name="eke010" />
		  <odin:gridDataCol name="djxe" />
		  <odin:gridDataCol name="费用分组" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
		<odin:gridRowNumColumn />	
		  <odin:gridColumn header="选择" width="40" dataIndex="check" editor="checkbox" edited="true"/>  
		  <odin:gridColumn header="项目名称" minChars="2" dataIndex="aka020" hideTrigger="true" onSelect="getMedicineById1"
		   tpl="medicineSearchCandidateTpl" pageSize="10" store="myDataStore" displayField="ake002"
		  	 editor="select" edited="true" upperOrLower="1" width="200"/>
		  <odin:gridColumn  header="规格"  dataIndex="aka074" width="60"/>
		  <odin:gridColumn  header="单位" dataIndex="aka052" width="60"/>
		  <odin:gridColumn hidden="true" header="费用发生日期" selectOnFocus="true" dataIndex="ake007" edited="true" editor="number" maxLength="8" minLength="8" width="100"/>
		  <odin:gridEditColumn  header="单价" selectOnFocus="true" dataIndex="aka068" editor="number" width="60"/>
		  <odin:gridEditColumn header="数量" selectOnFocus="true" dataIndex="akc226" editor="number" width="60"/>		  
		  <odin:gridColumn header="金额"  countType="sum" editor="number" edited="false" dataIndex="aae019" width="60"/>
		  <odin:gridColumn  hidden="true" header="自负比例"  dataIndex="aka069" width="60"/>
		  <odin:gridColumn header="自负比例" dataIndex="zfbl" width="60"/>
		  <odin:gridColumn header="自负费用" dataIndex="zffy" editor="number" edited="false" countType="sum" width="60"/>
		  <odin:gridColumn header="进口自负比例" dataIndex="jkzfbl" width="80"/>
		  <odin:gridColumn header="进口自付费用" dataIndex="jkzffy" editor="number" edited="false" width="80"/>
		  <odin:gridColumn header="限额自付" dataIndex="akc268" width="80"/>
		  <odin:gridColumn hidden="true" dataIndex="aka070"/>
		  <odin:gridColumn header="合计自付费用" dataIndex="eke022" editor="number" edited="false" width="80"/>
		  <odin:gridColumn hidden="true" dataIndex="eke023"/>
		  <odin:gridColumn hidden="true" dataIndex="eke024"/>
		  <odin:gridColumn hidden="true" header="目录ID" dataIndex="aaz231"/>
		  <odin:gridColumn hidden="true" header="发票" dataIndex="aka063"/>
		  <odin:gridColumn hidden="true" header="收费等级" dataIndex="aka065"/>
		  <odin:gridColumn hidden="true" header="目录类别" dataIndex="ake003"/>
		  <odin:gridColumn hidden="true" header="限制标志" dataIndex="eke010" editor="select" codeType="EKE010" width="80"/>
		  <odin:gridColumn hidden="false" header="单价限额" dataIndex="djxe" width="80"/>		  
		  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
	</odin:gridColumnModel>
    <odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>		
	</odin:editgrid>
	
	<div id="test1">
			<table border="0" id="myform1" align="center" width="96%"  cellpadding="0" cellspacing="0">
			<odin:tabLayOut />
				<tr>	
			     <odin:textEdit property="akb081" label="总费用" readonly="true" size="18"/>	
			     <odin:textEdit property="eke060" label="乙类自负" readonly="true" size="18"/>	
			     <odin:textEdit property="ake051" label="自费费用" readonly="true" size="18"/>	
			     <odin:textEdit property="akc264" label="医保费用" readonly="true" size="18"/>				        
			   </tr>
			   <tr> 
			   	 <odin:textEdit property="aka151" label="起付标准" readonly="true" size="18"/>	
			   	 <odin:textEdit property="eke020" label="转院自负" readonly="true" size="18"/>				
			     <odin:textEdit property="akc228" label="合计自负" readonly="true" size="18"/>			     		     
			   </tr>
			   <tr>	
			     <odin:textEdit property="aae019_t" label="统筹支付" readonly="true" size="18"/>	
			     <odin:textEdit property="aae019_d" label="大额支付" readonly="true" size="18"/>	
			     <odin:textEdit property="aae019_b" label="补助支付" readonly="true" size="18"/>	
			     <odin:textEdit property="aae019_z" label="专项支付" readonly="true" size="18"/>				        
			   </tr>
			   <tr> 
			   	 <odin:textEdit property="aae019_l" label="劳模支付" readonly="true" size="18"/>	
			   	 <odin:textEdit property="aae019_g" label="个帐支付" readonly="true" size="18"/>
			   	 <odin:textEdit property="akb067" label="现金支付" readonly="true" size="18"/>					
			     <odin:textEdit property="elc007" label="合计报销" readonly="true"  size="18"/>		     		     
			   </tr>
			   <tr> 
			   	 <odin:textEdit property="eke045" label="民政救助" readonly="true" size="18"/>	
			   	 <odin:textEdit property="eke046" label="民政优抚" readonly="true" size="18"/>
			   	 <odin:textEdit property="eke080" label="民政合计" readonly="true" size="18"/>			     		     
			   </tr>
			</table>
	</div>
	
	<table width="100%"><tr><td align="center">
	<odin:groupBoxNew title="计算结果" contentEl="test1" property="mygroupBox"></odin:groupBoxNew>	
	</td></tr></table>
	
	<odin:gridSelectColJs name="eke034" codeType="EKE034"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eka014" codeType="EKA014"></odin:gridSelectColJs>
	<odin:grid property="grid2" title="分段信息" width="778" height="200" autoFill="false">
		<odin:gridJsonDataModel>
		  <odin:gridDataCol name="eke034" />
		  <odin:gridDataCol name="eka014" />
		  <odin:gridDataCol name="eke031" type="float"/>
		  <odin:gridDataCol name="eke032" type="float"/>
		  <odin:gridDataCol name="aae185" type="float"/>
		  <odin:gridDataCol name="aae013" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		  <odin:gridRowNumColumn />
		  <odin:gridColumn  header="分段名" codeType="EKE034" editor="select" dataIndex="eke034" width="80"/>
		  <odin:gridColumn  header="医保支付类型" codeType="EKA014" editor="select" dataIndex="eka014" width="80"/>
		  <odin:gridColumn  header="进入分段额"  dataIndex="eke031" width="80"/>
		  <odin:gridColumn  header="分段支付费用" dataIndex="eke032" width="80"/>
		  <odin:gridColumn  header="报销比例"  dataIndex="aae185" width="80"/>
		  <odin:gridColumn  header="计算公式" dataIndex="aae013" width="280" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
 			{
        		data:[]
    		}				
		</odin:gridJsonData>		
	</odin:grid>
</odin:form>
<script>
	Ext.onReady(function(){			
		 setTimeout(Ext.getCmp('grid2').hide(),100);
	});
</script>
<script>
	Ext.onReady(function(){			
		 setTimeout(Ext.getCmp('mygroupBox').hide(),100);
	});
</script>
<script>
	Ext.onReady(function(){
		getAka035();	
		document.getElementById("div_table").style.display="none";
		document.all.eke053.checked=false;
    	document.all.prepayFlag.value="0";	
	});
</script>	
</odin:base>
</body>
</html>

