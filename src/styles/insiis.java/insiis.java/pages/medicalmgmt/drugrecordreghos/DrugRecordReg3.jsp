<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>药品备案登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="DrugRecordReg.js"></script>
<script type="text/javascript" src="checkMsgInfoStub.js"></script>
<script type="text/javascript" src="getHospitalStub.js"></script>
<script type="text/javascript" src="queryDrugStub.js"></script>
</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="审核通过(<U>S</U>)" handler="tongguo" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="审核不通过(<U>S</U>)" handler="butongguo" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="deleteInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:form   action="/com/insigma/siis/local/module/medicalmgmt/drugrecordreg/Save3Action.do?method=save3" method="post">

<odin:hidden property="aac001"/>
<odin:hidden property="flag"/>
<odin:hidden property="mode" value="3"/>
<odin:hidden property="numids"/>
<odin:hidden property="ekc207aa"/>
<odin:hidden property="rizhi"/>
</odin:form>
<odin:groupBox title="信息输入" width="778">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
		<tr>
			<odin:select property="flagff" label="状态" value='0' data="['0','新增'],['4','修改'],['3','删除']"></odin:select>
			<td><odin:button handler="setgrid2" text="查询"></odin:button></td>
   		</tr>
	</table>
	</odin:groupBox>


<odin:gridSelectColJs name="ake001f" codeType="AAZ232"></odin:gridSelectColJs>
<odin:editgrid property="grid2" sm="checkbox" autoFill="false" rowDbClick="doDbClick"
url="/common/pageQueryAction.do?method=query"
 title="未审核列表" collapsible="false" width="785" height="200">
<odin:gridJsonDataModel>
		<odin:gridDataCol name="check" />
		<odin:gridDataCol name="zhuangtai" />
		<odin:gridDataCol name="aac003f" />
		<odin:gridDataCol name="eac001f" />
       <odin:gridDataCol name="ekc207f" />
       <odin:gridDataCol name="aac001f" />
       <odin:gridDataCol name="ake021f" />
	   <odin:gridDataCol name="ake024f" />
	   <odin:gridDataCol name="ekc208f" />
	   <odin:gridDataCol name="aae041f" />
	   <odin:gridDataCol name="aae042f" />      	  
	   <odin:gridDataCol name="aae030f" />
	   <odin:gridDataCol name="ake001f" />
	   <odin:gridDataCol name="aae031f" />
	   <odin:gridDataCol name="ekc209f" />
	   <odin:gridDataCol name="ekc210f" />	
	   <odin:gridDataCol name="ekc211f" />	 
	   <odin:gridDataCol name="aaz107f" /> 
	   <odin:gridDataCol name="numidf" /> 
	   <odin:gridDataCol name="aae044f" isLast="true"/>	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	 
	<odin:gridColumn  header="selectall" gridName="grid2" dataIndex="check" width="30" editor="checkbox"  edited="true"/>
		<odin:gridColumn  header="状态" dataIndex="zhuangtai" width="100"/>
	  <odin:gridColumn  header="姓名" dataIndex="aac003f" width="100"/>
	  <odin:gridColumn  header="社保编号" dataIndex="eac001f" width="100"/>	  
	  <odin:gridColumn  header="" hidden="true" dataIndex="aac001f" width="100"/>
	   <odin:gridColumn  header="医疗机构id" hidden="true" dataIndex="aaz107f"  width="160" />
	   <odin:gridColumn  header="医疗机构" dataIndex="aae044f"  width="160" hidden="true"/>
	   <odin:gridColumn  header="主id" dataIndex="numid"  width="160" hidden="true"/>
	  <odin:gridColumn  header="主治医生" dataIndex="ake021f"  width="70"  />
	  <odin:gridColumn  header="诊断" dataIndex="ake024f"  width="70"  />
	   <odin:gridColumn  header="药品" dataIndex="ake001f"   codeType="aaz232"  editor="select" width="160"/>
	  <odin:gridColumn  header="治疗方案" dataIndex="ekc208f"  width="70"  />
	  <odin:gridColumn  header="备案开始时间" dataIndex="aae030f" width="100"/>
	  <odin:gridColumn  header="备案终止时间" dataIndex="aae031f" width="100"/>
	  <odin:gridColumn  header="治疗开始时间" dataIndex="aae041f" width="100"/>
	  <odin:gridColumn  header="治疗终止时间" dataIndex="aae042f" width="100"/>
	  <odin:gridColumn  header="每日用量" dataIndex="ekc209f" width="160"/>
	  <odin:gridColumn  header="一个疗程用量" dataIndex="ekc210f" width="160"/>
	  <odin:gridColumn  header="疗程数量" dataIndex="ekc211f" width="160" isLast="true"  />	 
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{   
			        data:[]
			    }
	</odin:gridJsonData>
</odin:editgrid>


<odin:gridSelectColJs name="ake001" codeType="AAZ232"></odin:gridSelectColJs>
<odin:editgrid property="grid3" sm="checkbox" autoFill="false" 
url="/common/pageQueryAction.do?method=query"
rowDbClick="doDbClick" title="登记明细信息" collapsible="false" width="785" height="200">
<odin:gridJsonDataModel>
       <odin:gridDataCol name="ekc207" />
       <odin:gridDataCol name="aac001" />
       <odin:gridDataCol name="ake021" />
	   <odin:gridDataCol name="ake024" />
	   <odin:gridDataCol name="ekc208" />
	   <odin:gridDataCol name="aae041" />
	   <odin:gridDataCol name="aae100" /> 
	   <odin:gridDataCol name="aae042" />      	  
	   <odin:gridDataCol name="aae030" />
	   <odin:gridDataCol name="aae031" />
	   <odin:gridDataCol name="ake001" />	
	   <odin:gridDataCol name="ekc209" />
	   <odin:gridDataCol name="ekc210" />	
	   <odin:gridDataCol name="ekc211" />	 
	   <odin:gridDataCol name="aaz107" /> 
	   <odin:gridDataCol name="aae044" isLast="true"/>
	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	 
	  <odin:gridColumn  header="" hidden="true" dataIndex="ekc207" width="100"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="aac001" width="100"/>
	   <odin:gridColumn  header="医疗机构id" hidden="true" dataIndex="aaz107"  width="160" />
	   <odin:gridColumn  header="医疗机构" dataIndex="aae044"  width="160" hidden="true"/>
	   <odin:gridColumn  header="审核状态" dataIndex="aae100"  width="70"  />
	  <odin:gridColumn  header="主治医生" dataIndex="ake021"  width="70"  />
	  <odin:gridColumn  header="诊断" dataIndex="ake024"  width="70"  />
	   <odin:gridColumn  header="药品" dataIndex="ake001"   codeType="aaz232"  editor="select" width="160"/>
	  <odin:gridColumn  header="治疗方案" dataIndex="ekc208"  width="70"  />
	  <odin:gridColumn  header="备案开始时间" dataIndex="aae030" width="100"/>
	  <odin:gridColumn  header="备案终止时间" dataIndex="aae031" width="100"/>
	  <odin:gridColumn  header="治疗开始时间" dataIndex="aae041" width="100"/>
	  <odin:gridColumn  header="治疗终止时间" dataIndex="aae042" width="100"/>
	  <odin:gridColumn  header="每日用量" dataIndex="ekc209" width="160"/>
	  <odin:gridColumn  header="一个疗程用量" dataIndex="ekc210" width="160"/>
	  <odin:gridColumn  header="疗程数量" dataIndex="ekc211" width="160" isLast="true"  />
	 

	 
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{   
			        data:[]
			    }
	</odin:gridJsonData>
</odin:editgrid>

</odin:base>
  

</body>
</html>

