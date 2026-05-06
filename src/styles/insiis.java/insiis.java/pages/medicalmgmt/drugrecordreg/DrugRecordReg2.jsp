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
	<odin:buttonForToolBar text="回执单打印（新）(<U>D</U>)" handler="printInfoNew" iconCls="iconToolBarBtnPrint"/>
	<odin:separator />
	<odin:buttonForToolBar text="回执单打印(<U>D</U>)" handler="printInfo" iconCls="iconToolBarBtnPrint"/>
	<odin:separator />
	<odin:buttonForToolBar text="更新(<U>S</U>)" handler="update" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="删除(<U>C</U>)" handler="deleteInfo"  iconCls="iconToolBarBtnRemove" />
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
<odin:form   action="/com/insigma/siis/local/module/medicalmgmt/drugrecordreg/SaveAction.do?method=save" method="post">

<odin:hidden property="ekc207"/>
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aaz107"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aae135"/>
<odin:hidden property="mode" value="2"/>
<odin:hidden property="flag"/>
<odin:hidden property="numid"/>
<odin:hidden property="flag1"/>
<odin:groupBox title="药品备份登记">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />

    <tr>
     
 
     <odin:select property="ake001" codeType="AAZ232" label="药品"   required="true" size="73"   colspan="7"/>
   
      
    </tr>
    <tr>
    <odin:textEdit property="ake021" label="主治医生"  size="27" />
       <odin:dateEdit property="aae030"  required="true" label="备案开始时间" onkeydown="doTab(this)"  colspan="2" onblur="doTime(this)" size="23"/>
       <odin:dateEdit property="aae031"  label="备案结束时间" onkeydown="doTab(this)" colspan="5"  onblur="doAae031(this)"  size="23"/>
    
    </tr>
      
     <odin:textEdit property="ake024" label="诊断" colspan="7"  size="82" />
      <tr>
    <odin:textEdit colspan="7" property="ekc208" label="治疗方案"  size="82" />
   </tr>
    <tr>
        <odin:dateEdit property="aae041"  required="true" label="治疗开始时间" onkeydown="doTab(this)"  colspan="2" onblur="doTime(this)" size="27"/>
        <odin:dateEdit property="aae042"  label="治疗结束时间" onkeydown="doTab(this)" colspan="2"  onblur="doAae042(this)"  size="27"/>
    	<odin:textEdit property="ekc213" label="规格" colspan="7"  size="25" />
    </tr>
    <tr>
    <odin:textEdit property="ekc209" label="每日用量" size="25" />	
    <odin:textEdit property="ekc210" label="一个疗程用量" size="25" />	
    <odin:textEdit property="ekc211" label="疗程数量" size="25" />	
    </tr>
  </table>
</odin:groupBox>

<odin:groupBox title="登记明细信息">
<table border="0" id="mytab2" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
    <tr>
     <odin:textEdit property="akb021_1"  label="定点机构1"  readonly="true" required="true" size="40"/>  
      <odin:textEdit property="akb0201"   readonly="true"  size="20"/>
	 <odin:select property="akb022_1" codeType="akb022"  readonly="true"  size="20" ></odin:select>
        <td>
	 <table>
	       <odin:textEdit property="g1" label="&nbsp;&nbsp;<a href=javascript:open1();>清空</a>" width="0" />				     		     		     
	 
      <odin:textEdit property="gaoji1" label="&nbsp;&nbsp;&nbsp;<a href=javascript:openOutMedOrgMgmtQuery1();>高级</a>" width="0" />	
 	 
			</table>
	</td>		   	 
	 <td></td><td></td><td></td><td></td>
   </tr>
   <tr>
     <odin:textEdit property="akb021_2"  label="定点机构2"   readonly="true"   size="40" />  
     <odin:textEdit property="akb0202"   readonly="true"  size="20"/>
	 <odin:select property="akb022_2" codeType="akb022"  readonly="true"  size="20" ></odin:select>
	  <td>
	 <table>
	     <odin:textEdit property="g2" label="&nbsp;&nbsp;<a href=javascript:open2();>清空</a>" width="0" />					     		     		     
	
	 
		</table>
	</td>		   	 
   
   </tr>
  <tr>
     <odin:textEdit property="akb021_3"  label="定点机构3"    readonly="true"  size="40" />  
     <odin:textEdit property="akb0203"   readonly="true"  size="20"/>     
	 <odin:select property="akb022_3" codeType="akb022"  readonly="true" size="20" ></odin:select>
	 <td>
	 <table>
	 	   <odin:textEdit property="g3" label="&nbsp;&nbsp;<a href=javascript:open3();>清空</a>" width="0" />					     		     		     
	  
	</table>
	</td>		   	 
   
   </tr>
   <tr>
     <odin:textEdit property="akb021_4"  label="定点机构4"    readonly="true"  size="40"/>   
     <odin:textEdit property="akb0204"   readonly="true"  size="20"/>          
	 <odin:select property="akb022_4" codeType="akb022"  readonly="true"  size="20" ></odin:select>
  <td>
	 <table>
	      <odin:textEdit property="g4" label="&nbsp;&nbsp;<a href=javascript:open4();>清空</a>" width="0" />				     		     		     
	 		</table>
		</td>
	</tr>
   

</table>
</odin:groupBox> 

</odin:form>

<odin:groupBox title="该药品使用额">
<table border="0" id="mytab2" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
	<tr>
     	<odin:select property="nd" label="年度" size="22"   colspan="1" data="['2015','2015'],['2016','2016']"  onchange="onQuery"/>
 	 	<odin:textEdit property="zy" label="已使用总额"  size="22" />
 	 	<odin:textEdit property="bndzy" label="本年度已使用总额"  size="22" />
    </tr>
</table>
</odin:groupBox> 
<odin:gridSelectColJs name="ake001" codeType="AAZ232"></odin:gridSelectColJs>

<odin:editgrid property="grid1" title="申请明细信息" rowDbClick="openToStop" 
 		pageSize="500" autoFill="false" url="/common/pageQueryAction.do?method=query"
 		width="785" height="300" isFirstLoadData="true" forceNoScroll="false" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
       <odin:gridDataCol name="ekc207" />
       <odin:gridDataCol name="aac001" />
       <odin:gridDataCol name="ake021" />
	   <odin:gridDataCol name="ake024" />
	   <odin:gridDataCol name="ekc208" />
	   <odin:gridDataCol name="aae041" />
	   <odin:gridDataCol name="aae042" />      	  
	   <odin:gridDataCol name="aae030" />
	   <odin:gridDataCol name="aae031" />
	   <odin:gridDataCol name="ake001" />	
	   <odin:gridDataCol name="ekc209" />
	   <odin:gridDataCol name="ekc210" />	
	   <odin:gridDataCol name="ekc211" />	 
	   <odin:gridDataCol name="aaz107" />
	   <odin:gridDataCol name="numid" /> 
	   <odin:gridDataCol name="aae044" isLast="true"/>
	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	 <odin:gridColumn  header="" hidden="true" dataIndex="numid" width="100"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="ekc207" width="100"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="aac001" width="100"/>
	   <odin:gridColumn  header="医疗机构id" hidden="true" dataIndex="aaz107"  width="160" />
	   <odin:gridColumn  header="医疗机构" dataIndex="aae044"  width="160" hidden="true"/>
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

