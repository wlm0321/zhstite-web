<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休异地就医二次报销</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="doCountStub.js"></script>
<script type="text/javascript" src="queryGrid1InfoStub.js"></script>
<script type="text/javascript" src="getGridInfoStub.js"></script>
<script type="text/javascript" src="RetiredTwoTimeReimbursement.js"></script>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
			  	function openHospitalInfoCommonQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
		if(rs){
			document.all.akb020.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue("sakb020",rs.aae044);
		}	
	}
	
	function getInfo1(record,index){
		document.all.aaz107.value=record.get('key');
		document.all.akb020.value=record.get('value');  
	}
</script> 

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="计算(<U>C</U>)" handler="count"/>
	<odin:separator />
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  isLast="true"  text="" />
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save"></odin:keyMapItem>
	<odin:keyMapItem key="Q" alt="true" fn="getGrid"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="count" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:form action="com/insigma/siis/local/module/medicalmgmt/retiredtwotimereimbursement/DoSaveAction.do?method=doSave" method="post">

	<odin:groupBox title="查询条件">
			<table border="0" id="myform" align="center" width="755"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			   <tr>   
				 <odin:dateEdit property="aae030" label="开始时间" onkeydown="doTab1(this)" onchange="checkAae030(this)"/> 
				 <odin:dateEdit property="aae031" label="结束时间" onkeydown="doTab(this)" onchange="checkAae031(this)"/>
				 <odin:select property="sakb020" hideTrigger="true" minChars="2" 
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" displayField="value" editor="true" tpl="odin.showValueAndFilterCodeFtl" onchange="getInfo1" size="30" label="医疗机构">		   
   				 </odin:select>
			   	  <odin:textEdit property="gaoji1" label="<a href=javascript:openHospitalInfoCommonQuery();>高级</a>" width="0" />
			   </tr> 
			   <tr>  	
			   	 <td colspan="5"></td>
			   	 <td ><odin:button text="查询(<U>Q</U>)" handler ="getGrid"/></td>			 
				 <odin:hidden property="aac001"/>
				 <odin:hidden property="aac003"/>
				 <odin:hidden property="eac001"/>
			     <odin:hidden property="aaz107"/>
			     <odin:hidden property="akb020"/>
			     <odin:hidden property="aaz217"/>
			     <odin:hidden property="aaz216"/>
			     <odin:hidden property="baocun"/>
			     <odin:hidden property="akc021"/>
			   </tr> 
			</table>
	</odin:groupBox>
	
	<odin:gridSelectColJs name="aka130" codeType="AKA130"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
	<odin:grid property="grid" autoFill="true" title="二次补偿报销记录" rowDbClick="doDbClick" width="780" height="200" >
	<odin:gridJsonDataModel>
			  <odin:gridDataCol name="eac001" />
			  <odin:gridDataCol name="aac003" />
			  <odin:gridDataCol name="aka130" /> 
			  <odin:gridDataCol name="akc021" />
			  <odin:gridDataCol name="aae044" />
			  <odin:gridDataCol name="ekc005" />
			  <odin:gridDataCol name="akb081" /> 
			  <odin:gridDataCol name="ake039" /> 
			  <odin:gridDataCol name="aka151" /> 
			  <odin:gridDataCol name="aae030" /> 
			  <odin:gridDataCol name="aae031" /> 
			  <odin:gridDataCol name="aaz216" /> 
			  <odin:gridDataCol name="aaz217" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>     
	 <odin:gridRowNumColumn />
			  <odin:gridColumn  header="社保编码" dataIndex="eac001" width="100" />
			  <odin:gridColumn  header="姓名" dataIndex="aac003"  width="100" />
			  <odin:gridColumn  header="报销类型" editor="select" codeType="AKA130" dataIndex="aka130" width="100"/>
			  <odin:gridColumn  header="待遇类别" dataIndex="akc021" editor="select" codeType="AKC021" width="100"/>
			  <odin:gridColumn hidden="true" header="就诊医院" dataIndex="aae044" width="100"/>
			  <odin:gridColumn  header="疾病名称" dataIndex="ekc005" width="100" hidden="true"/>
			  <odin:gridColumn  header="总费用" dataIndex="akc264" width="80"/>
			  <odin:gridColumn  header="统筹费用" dataIndex="ake039" width="80"/>
			  <odin:gridColumn  header="起付标准额" dataIndex="aka151"  width="80"/>
			  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="80"/>
			  <odin:gridColumn  header="结束时间" dataIndex="aae031"  width="80"/>
			  <odin:gridColumn hidden="true" header="结算ID" dataIndex="aaz216"  width="80"/>
			  <odin:gridColumn hidden="true" header="人员医疗就诊ID" isLast="true" dataIndex="aaz217" width="100"/>
	</odin:gridColumnModel>
	<odin:gridJsonData>
		 	{
		        data:[]
		    }				
	</odin:gridJsonData>		
	</odin:grid>
	
	<odin:gridSelectColJs name="aka020"></odin:gridSelectColJs>
	<odin:editgrid property="grid1" autoFill="false" topBarId="myToolBar" counting="true" grouping="true" groupCol="费用分组" width="780" height="200" title="费用明细信息" >
	<odin:gridJsonDataModel>	
		  <odin:gridDataCol name="ake006" />   
		  <odin:gridDataCol name="aka074"/>
		  <odin:gridDataCol name="aka068" />
		  <odin:gridDataCol name="akc226" />
		  <odin:gridDataCol name="aae019" />
		  <odin:gridDataCol name="aka069" />
		  <odin:gridDataCol name="akc228"/>
		  <odin:gridDataCol name="eke006" />
		  <odin:gridDataCol name="eke008" />
		  <odin:gridDataCol name="akc268" />
		  <odin:gridDataCol name="eke022" />
		  <odin:gridDataCol name="aaz231" />
		  <odin:gridDataCol name="费用分组" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
		<odin:gridRowNumColumn />	 
		  <odin:gridColumn header="项目名称" dataIndex="ake006" width="200"/>
		  <odin:gridColumn header="规格"  dataIndex="aka074" width="60"/>
		  <odin:gridColumn header="单价" dataIndex="aka068" width="60"/>
		  <odin:gridColumn header="数量" dataIndex="akc226" width="60"/>
		  <odin:gridColumn header="金额"  dataIndex="aae019" countType="sum" width="60"/>
		  <odin:gridColumn header="自负比例" dataIndex="aka069" width="60"/>
		  <odin:gridColumn header="自负费用" dataIndex="akc228" countType="sum" width="60"/>
		  <odin:gridColumn header="进口自负比例" dataIndex="eke006" width="80" hidden="true"/>
		  <odin:gridColumn header="进口自付费用" dataIndex="eke008" width="80" hidden="true"/>
		  <odin:gridColumn header="限额自付" dataIndex="akc268" width="80"/>
		  <odin:gridColumn header="合计自付费用" dataIndex="eke022" width="80"/>
		  <odin:gridColumn hidden="true" header="目录ID" dataIndex="aaz231" hidden="true"/>
		  <odin:gridColumn hidden="true" dataIndex="费用分组" isLast="true"/>
	</odin:gridColumnModel>
    <odin:gridJsonData>
 		{
        	data:[]
    	}				
	</odin:gridJsonData>		
	</odin:editgrid>

	<div id="test1">
			<table border="0" id="myform1" align="center" width="755"  cellpadding="0" cellspacing="0">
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
			</table>
	</div>
	
	<table width="100%"><tr><td align="center">
	<odin:groupBoxNew title="计算结果" contentEl="test1" property="mygroupBox"></odin:groupBoxNew>	
	</td></tr></table>
	
	<odin:gridSelectColJs name="eke034" codeType="EKE034"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="eka014" codeType="EKA014"></odin:gridSelectColJs>
	<odin:grid property="grid2" title="分段信息" width="780" height="200" autoFill="false">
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
</odin:base>
</body>
</html>

