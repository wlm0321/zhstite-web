<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>异地生存资格认证</title>
<odin:head/>
<script type="text/javascript" src="OldPrint.js"></script>
<script type="text/javascript" src="findOldageInfoStub.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>	
	<table>
		<tr>
			<td height="26">&nbsp;</td>
		</tr>
	</table>
	
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aic161" codeType="aic161" ></odin:gridSelectColJs> 
		<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs> 
		
	
	<odin:floatDiv property="floatToolDiv"></odin:floatDiv>	
		<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
 			<odin:fill/>
 			<odin:opLogButtonForToolBar />	
 			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" />			
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
 			<odin:buttonForToolBar text="打印" handler="save(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" isLast="true"></odin:buttonForToolBar> 				
		</odin:toolBar>	
		<odin:groupBox title="待遇信息">
			
			<tr>
				<td>
				<table>	
					<tr>
						
						<td><odin:select property="eae003" label="险种" codeType="eae003" size="20" readonly="true" filter="aaa102 in ('10','11')"  /></td>																					
						<td><odin:dateEdit property="time" label="查询时间" format='Ym' />	</td>
						<td><odin:textEdit property="aae013"   size="48" label="备注" value=" "/></td>
				</table>
				</td>
			</tr>
		</odin:groupBox>
<table width="100%" align="center" >
<odin:toolBar property="myToolBar2">
			<odin:separator />
			<odin:fill></odin:fill>  
			<odin:separator />
			<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>

<tr>
	<td>					
	<odin:editgrid property="list" autoFill="false"    title="人员信息" topBarId="myToolBar2" sm="row" width="775" height="440" >
		<odin:gridDataModel >
				<odin:gridDataCol name="check"/>
				<odin:gridDataCol name="row1"/>	
				<odin:gridDataCol name="aac001"/>	
				<odin:gridDataCol name="eac001"/>
				<odin:gridDataCol name="aac003"/>
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac004"/>		 
			  	<odin:gridDataCol name="aic162"/>
			  	<odin:gridDataCol name="aab301"/>
			  	<odin:gridDataCol name="aab004"/>
			 	<odin:gridDataCol name="aab001"/>
			 	<odin:gridDataCol name="hjgz"/>		 		 		
			 	<odin:gridDataCol name="glflbt"/>	
			 	<odin:gridDataCol name="jtf"/>	
			 	<odin:gridDataCol name="dftxf"/>	
			 	<odin:gridDataCol name="wcf"/>	
			 	<odin:gridDataCol name="fzbt"/>	
			 	<odin:gridDataCol name="mqbt"/>	
			 	<odin:gridDataCol name="zz"/>	
				<odin:gridDataCol name="lxlf" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="selectall" gridName="list" width="25" dataIndex="check" editor="checkbox" edited="true" />
				<odin:gridColumn  header="流水号" dataIndex="row1" width="30"/>
				<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="10" hidden="true"/>	
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
			    <odin:gridColumn  header="单位区"  dataIndex="aab301" width="60" editor="select" codeType="AAB301" edited="false"/>
			    <odin:gridColumn  header="单位编码"  dataIndex="aab001" width="60"/>
			    <odin:gridColumn  header="单位名称"  dataIndex="aab004" width="120"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="100"/>
				<odin:gridColumn  header="性别" dataIndex="aac004"  width="30" dataIndex="aac004" editor="select" codeType="aac004" edited="false" />				
				<odin:gridColumn  header="离退休日期" dataIndex="aic162"  width="50" />	
				<odin:gridColumn  header="合计工资" dataIndex="hjgz"  width="50" />	
				<odin:gridColumn  header="高龄护理补贴" dataIndex="glflbt"  width="100" />
				<odin:gridColumn  header="交通费" dataIndex="jtf"  width="100" />
				<odin:gridColumn  header="电话通讯费" dataIndex="dftxf"  width="100" />
				<odin:gridColumn  header="午餐费" dataIndex="wcf"  width="100" />
				<odin:gridColumn  header="房租补贴" dataIndex="fzbt"  width="100" />
				<odin:gridColumn  header="煤气补贴" dataIndex="mqbt"  width="100" />
				<odin:gridColumn  header="浙组(08)41护理费月增" dataIndex="zz"  width="100" />														
				<odin:gridColumn  header="离休两费" dataIndex="lxlf" width="100" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
     				   data:[]
   					 }
			</odin:gridJsonData>
	</odin:editgrid>
	</td>
</tr>	
</table>
<script>
	Ext.onReady(function(){	
		
		document.all.time.value=SysParam.pyym.toString(); //默认设置页面年度
		//alert(Date.addMonthYM(SysParam.pyym.toString(),-1));
		
		if(MDParam.param1 == "RTTRMT_CALC_CORP" ){	
			odin.setSelectValue("eae003","10");
		}
		
		
		
		
		if(MDParam.param1 == "RTTRMT_CALC_SY"){	
			odin.setSelectValue("eae003","11");
			
		}
		
		
		
		
		
			
	});	
</script>

</odin:base>
</body>
</html>
<tags:SysParam />

