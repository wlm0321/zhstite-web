<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>财务取用友科目规则参数</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="financesubject.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="loadStub.js"></script>
</head>
<body>
<odin:base>
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询" handler="getQuery"  />
	<odin:buttonForToolBar  text="保存" handler="getSave" />
	<odin:buttonForToolBar isLast="true" text="关闭"  />
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/financesubject/SaveAndUpdateAction.do?method=saveAndUpdate" method="post">
<odin:groupBox title="财务取用友科目规则参数维护"> 
  <odin:hidden property="ead003"/>
  <table>
  	<tr>
  	<odin:select property="ead005" editor="false"  label="账套名称" codeType="EAD005"  required="true" invalidText="账套名称不能为空"/>
  	<odin:textEdit property="ead004" label="科目编码"  required="true" invalidText="科目编码不能为空"  />
  	<odin:textEdit property="ead006" label="科目名称"     />
  	</tr>
  	<tr>
  	<odin:select property="ead011" editor="false"  codeType="EAD011" label="借贷方向"   required="true"  invalidText="借贷方向不能为空"/>
  	<odin:select property="ead007" editor="false" value="1" codeType="EAD007" label="是否部门核算"  required="true"  invalidText="是否部门核算不能为空"/>
  	<odin:select property="ead008" editor="false" value="1" codeType="EAD008" label="是否项目核算"  required="true"  invalidText="是否项目核算不能为空"/>
  	</tr>
  	<tr>
  	<odin:textIconEdit property="aae044"  readonly="true" label="定点医疗机构名称"    iconClick="openHospitalInfoCommonQuery"></odin:textIconEdit>
  	<odin:hidden property="aaz107"/>
  	<odin:select property="ead009" editor="false" value="1" codeType="EAD009" label="是否客户往来"  required="true"  invalidText="是否客户往来不能为空"/>
  	<odin:select property="ead010" editor="false" value="1" codeType="EAD010" label="是否供应商往来"  required="true"  invalidText="是否供应商往来不能为空"/>
  	</tr>
  	<tr>
  	<odin:textIconEdit property="dis_aaa157" size="80" readonly="true" label="基金款项代码" required="true" colspan="4" invalidText="基金款项代码不能为空" iconClick="openaaa157"></odin:textIconEdit>
  	<odin:hidden property="aaa157" />
  	</tr>
  	<tr>
  	<odin:textIconEdit property="dis_aaa121" size="80" readonly="true" label="业务类型" required="false" colspan="4" iconClick="openaaa121"></odin:textIconEdit>
  	<odin:hidden property="aaa121" />
  	</tr>
  	<tr>
  	<odin:textIconEdit property="dis_aab019" size="80" readonly="true" label="单位性质" required="false" colspan="4" iconClick="openaab019"></odin:textIconEdit>
  	<odin:hidden property="aab019" />
  	</tr>
  	<tr>
  	<odin:textIconEdit property="dis_aab020" size="80" readonly="true" label="经济类型" required="false" colspan="4" iconClick="openaab020"></odin:textIconEdit>
  	<odin:hidden property="aab020" />
  	</tr>
  	<tr>
  	<odin:textIconEdit property="dis_eab009" size="80" readonly="true" label="所属乡镇" required="false" colspan="4" iconClick="openeab009"></odin:textIconEdit>
  	<odin:hidden property="eab009" />
  	</tr>
  	<tr>
  	<odin:select property="aae100" editor="false" codeType="AAE100" value="1" label="当前有效标记"  required="true" invalidText="当前有效标记不能为空" />
  	<odin:select property="ead166" editor="false" value="0" codeType="EAD166" label="负数处理方式"  required="false"  />
  	<odin:select property="ead149" editor="false" value="0" codeType="EAD149" label="导出汇总标记"  required="true"  invalidText="导出汇总标记不能为空"/>
  	</tr>
  </table>
</odin:groupBox>
</odin:form>
<div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="ead005" codeType="EAD005" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead011" codeType="EAD011" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead010" codeType="EAD010" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead009" codeType="EAD009" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead008" codeType="EAD008" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead007" codeType="EAD007" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="aaz107" codeType="AAZ107" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead166" codeType="EAD166" ></odin:gridSelectColJs>
 		<odin:gridSelectColJs name="ead149" codeType="EAD149" ></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ad02list"  title="财务取用友科目规则参数信息" width="780"
			height="500" applyTo="div_grid1"  rowDbClick="doRowDClick"   >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead003" />
				<odin:gridDataCol name="ead005" />
				<odin:gridDataCol name="ead004" />
				<odin:gridDataCol name="ead006" />
				<odin:gridDataCol name="ead007" />
				<odin:gridDataCol name="ead008" />
				<odin:gridDataCol name="ead009" />
				<odin:gridDataCol name="ead010" />
				<odin:gridDataCol name="ead011" />
				<odin:gridDataCol name="aaa157_s" />
				<odin:gridDataCol name="aaa157" />
				<odin:gridDataCol name="aaa121_s" />
				<odin:gridDataCol name="aaa121" />
				<odin:gridDataCol name="aab019_s" />
				<odin:gridDataCol name="aab019" />
				<odin:gridDataCol name="aab020_s" />
				<odin:gridDataCol name="aab020" />
				<odin:gridDataCol name="eab009" />
				<odin:gridDataCol name="aaz107" />
				<odin:gridDataCol name="aae100" />
				<odin:gridDataCol name="ead166" />
				<odin:gridDataCol name="ead149" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="参数ID" align="center"
					width="40" dataIndex="ead003" hidden="true"/>
				<odin:gridColumn header="账套编码"  width="40" dataIndex="ead005" align="center" 
				codeType="EAD005" editor="select" edited="false"  />
				<odin:gridColumn  header="科目编码" align="center"
					width="40" dataIndex="ead004" />
				<odin:gridColumn  header="科目名称" 
					width="150" dataIndex="ead006" renderer="renderDigest" />
				<odin:gridColumn header="是否部门核算"  width="40" dataIndex="ead007" align="center" 
				codeType="EAD007" editor="select" edited="false" hidden="true"/>
				<odin:gridColumn header="是否项目核算"  width="40" dataIndex="ead008" align="center" 
				codeType="EAD008" editor="select" edited="false" hidden="true"/>
				<odin:gridColumn header="是否客户往来"  width="40" dataIndex="ead009" align="center" 
				codeType="EAD009" editor="select" edited="false" hidden="true"/>
				<odin:gridColumn header="是否供应商往来"  width="40" dataIndex="ead010" align="center" 
				codeType="EAD010" editor="select" edited="false" hidden="true"/>
				<odin:gridColumn header="借贷方向"  width="40" dataIndex="ead011" align="center" 
				codeType="EAD011" editor="select" edited="false" />
				<odin:gridColumn  header="基金款项名称" 
					width="70" dataIndex="aaa157_s" renderer="renderDigest"/>
				<odin:gridColumn  header="基金款项编码" align="center"
					width="70" dataIndex="aaa157" hidden="true" renderer="renderDigest"/>
				<odin:gridColumn  header="业务类型名称" 
					width="70" dataIndex="aaa121_s" renderer="renderDigest"/>
				<odin:gridColumn  header="业务类型" 
					width="70" dataIndex="aaa121" hidden="true" renderer="renderDigest"/>
				<odin:gridColumn  header="单位性质名称" 
					width="70" dataIndex="aab019_s" renderer="renderDigest"/>
				<odin:gridColumn  header="单位性质" 
					width="70" dataIndex="aab019" hidden="true" renderer="renderDigest"/>
				<odin:gridColumn  header="经济类型名称" 
					width="70" dataIndex="aab020_s" renderer="renderDigest"/>
				<odin:gridColumn  header="经济类型" 
					width="70" dataIndex="aab020" hidden="true" renderer="renderDigest"/>
				<odin:gridColumn  header="所属乡镇名称" 
					width="70" dataIndex="eab009_s" renderer="renderDigest" />
				<odin:gridColumn  header="所属乡镇" 
					width="70" dataIndex="eab009" hidden="true" renderer="renderDigest"/>
				<odin:gridColumn header="医疗机构ID"  width="40" dataIndex="aaz107" 
				codeType="AAZ107" editor="select" edited="false" hidden="true" />
				<odin:gridColumn header="当前有效标记"  width="40" dataIndex="aae100" align="center" 
				codeType="AAE100" editor="select" edited="false"  />
				<odin:gridColumn header="负数处理方式"  width="40" dataIndex="ead166" align="center" 
				codeType="EAD166" editor="select" edited="false" hidden="true" />
				<odin:gridColumn header="导出汇总标记"  width="40" dataIndex="ead149" align="center" 
				codeType="EAD149" editor="select" edited="false" hidden="true" isLast="true"/>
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

