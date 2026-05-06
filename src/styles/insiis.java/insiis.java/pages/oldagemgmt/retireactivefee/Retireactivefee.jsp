<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<script type="text/javascript" src="Retireactivefee.js"></script>
<script type="text/javascript" src="findOldageInfoStub.js"></script>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>离休人员活动费用登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/oldagemgmt/retireactivefee/SaveAction.do?method=save" method="post">	
<tags:ShortcutKey/>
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
			<odin:buttonForToolBar text="查询(<U>Q</U>)"  handler="doQuery" iconCls="iconToolBarBtnQuery" />			
			<odin:buttonForToolBar text="清屏(<U>C</U>)" handler="clear" iconCls="iconToolBarBtnClearall" />
			<odin:buttonForToolBar  text="计算(<U>C</U>)" handler="compute" iconCls="iconToolBarBtnCompute"/>
			<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" isLast="true" iconCls="iconToolBarBtnSave" />
		</odin:toolBar>
<odin:groupBox title="单位信息">
			<td colspan="6">
							<table>
								<tr >								
							<tags:BasicCorpInfoSimple dispWidth="540"  required="true" /> 							 		 
								</tr>
							</table>
			</td>
		    		       		
			<table >				
				<tr>
					<odin:textEdit property="aae001" label="年度"  required="true" />
					<odin:select property="eib001" label="领取项目" codeType="eib001"  required="true"/>				
					<odin:dateEdit property="eib002" label="领取时间"  required="true" onchange="doChangeDate(this)"/>					 
				</tr>

				<tr>						
					<odin:textEdit property="eic007" label="本地每人金额" value="0"   onchange="eic007doChange()"/>					
					<odin:textEdit property="eic008" label="异地每人金额"  value="0"  onchange="eic008doChange()"/> 
					<odin:textEdit property="eac046" label="金额总计"  required="true"  readonly="true" />
				</tr>
			     <tr>										
					<odin:textEdit property="aae133" label="领取人姓名"  required="true" /> 
					<odin:textEdit property="aae136" label="领取人证件号码"  required="true" />
					<odin:textEdit property="aae013" label="备注"/>
				</tr>
				 <tr>	
				 	<odin:textEdit property="aae009" label="账户名称"/>									
					<odin:select property="aae008" label="开户银行" codeType="AAE008"  /> 
					<odin:textEdit property="aae010" label="账号"  />
					
				</tr>				
			</table>
		</odin:groupBox>
<table width="100%" align="center" >
<odin:gridSelectColJs name="aac004" codeType="aac004" />
<tr>
	<td>					
	<odin:editgrid property="list" title="单位人员信息" forceNoScroll="true"   width="775" height="340"  >
		<odin:gridDataModel >
				<odin:gridDataCol name="check"/>	
				<odin:gridDataCol name="eaz049"/>			
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="aaz001"/>
				<odin:gridDataCol name="eab009"/>
				<odin:gridDataCol name="eac001"/>
				<odin:gridDataCol name="aac003"/>
			  	<odin:gridDataCol name="aae135"/>
			  	<odin:gridDataCol name="aac004"/>			  	
			  	<odin:gridDataCol name="aab001"/>			  	
			  	<odin:gridDataCol name="eae007"/>
			  	<odin:gridDataCol name="aic161"/>
			  	<odin:gridDataCol name="aic162"/>
			  	<odin:gridDataCol name="aab004"/>
			  	<odin:gridDataCol name="aaz159"/>	
			  	<odin:gridDataCol name="eac046" isLast="true"/>	 
			</odin:gridDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn/>
				<odin:gridColumn  header="selectall" gridName="list" dataIndex="check" editor="checkbox" edited="true"  />
				<odin:gridColumn  header="异地发放银行"  dataIndex="eaz049" width="10" hidden="true"/>
				<odin:gridColumn  header="人员ID"  dataIndex="aac001" width="10" hidden="true"/>
				<odin:gridColumn  header="单位ID"  dataIndex="aaz001" width="10" hidden="true"/>
				<odin:gridColumn  header="街道"  dataIndex="eab009"  hidden="true"/>			
			    <odin:gridColumn  header="社保编码"  dataIndex="eac001" width="80"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="80"/>
				<odin:gridColumn  header="性别" dataIndex="aac004"   width="50"    codeType="aac004"  editor="select"  />				
				<odin:gridColumn  header="单位编码" dataIndex="aab001"  width="80"  hidden="true"/>
				<odin:gridColumn  header="单位名称" dataIndex="aab004"  width="80"  hidden="true"/>
				<odin:gridColumn  header="待遇享受开始年月" dataIndex="eae007"  width="50" hidden="true"/>
				<odin:gridColumn  header="离退休类别" dataIndex="aic161"  width="50"  hidden="true"/>
				<odin:gridColumn  header="离退休日期" dataIndex="aic162"  width="100"  hidden="true"/>
				<odin:gridColumn  header="人员参保关系ID" dataIndex="aaz159"  width="100" hidden="true"/>	
				<odin:gridColumn  header="发放金额" dataIndex="eac046"     edited="true"     width="100" editor="number"   isLast="true"/>								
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
			
			document.all.aae001.value=SysParam.pyym.toString().substring(0,4); //默认设置页面年度
	});	
</script>	
</odin:form>		
</odin:base>
</body>
</html>
<tags:SysParam />

