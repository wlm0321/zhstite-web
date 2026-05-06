<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<script type="text/javascript">
	function changeMargin()
	{
	   document.getElementById("org").style.marginTop="0px";
	}
</script>
<script type="text/javascript" src="checkPersonBatchInsureInfoStub.js"></script>
<script type="text/javascript" src="personbatchinsure.js"></script>
<script type="text/javascript" src="findEac066Stub.js"></script>
<script type="text/javascript" src="checkaaz001Stub.js"></script>
<script type="text/javascript" src="getUnitsInfoStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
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
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>
	<odin:buttonForToolBar  text="盘片导入(<u>X</u>)"  handler="excuteExcel" />	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:keyMap property="testAddKey2">
	<odin:keyMapItem key="X" alt="true"  fn="excuteExcel" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<odin:form action="/com/insigma/siis/local/module/insuredmgmt/batchinsure/SaveAction.do?method=save" method="post">
<table width="100%">

 <tr>
           <td>
			<odin:groupBox title="单位信息">
				<table border="0" id="org" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
	                  <tags:BasicCorpInfoSimple dispWidth="540" selectSuccess="getUnitsInsureInfo" selectFailure="orgSearch"/>
				   </tr>
				     <tr>
				   <odin:select property="eac070" label="人员状态"  editor="false"  codeType="EAC070" value="0" filter="(aaa102 in('0','2'))" readonly="false" value="0"/>
				   </tr>			    		   			    		   
				</table>
			</odin:groupBox>
		   </td>	
		</tr>	

 <tr valign="top">
         <td>
         <!--     <div style="display:none">  -->
         <div style="">
			<odin:groupBox title="业务信息">
				<table border="0" id="yw" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <odin:tabLayOut />			
				   <tr>
				   <td>
				   	<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 		<odin:tabLayOut/>	
	     			 <odin:select property="aac050" label="人员参保变更类型" codeType="AAC050" editor="false"  filter="(aaa102 in(01,02,03,04,20,21))"   required="true" 
	    			 onchange="filterAae160()" />  
					 <odin:select property="aae160"  label="变动原因"    codeType="AAE160"  editor="false" value="" required="true" />
					 <odin:dateEdit property="aae030_str" label="参保日期" format="Ym"  readonly="false"  onchange="changeTime()"/>
					  	</table>
				   	</td>
	  			   </tr>
	  			   <tr>
	  			 
	  			    	<odin:select property="aac012" label="个人身份"    codeType="AAC012"   required="true" onchange="eac151check()"/>	
				     	<odin:select property="eac066" label="参保身份"    codeType="EAC066"    required="true" />
				  
				   </tr>
				   <tr>	
				   <odin:hidden property="aab001_" />
				   <odin:hidden property="aab004_" />
					   <odin:hidden property="aae030" />
					   <odin:hidden property="eab014" />
					      <!--  <odin:select property="aac012" label="个人身份"    codeType="AAC012"   required="true" onchange="eac151check()"/>	
				     <odin:select property="eac066" label="参保身份"    codeType="EAC066"    required="true" />
				      <odin:select property="aac013"  label="用工性质" codeType="AAC013" editor="false" required="true" value="2" onchange="addaac013"/>	 -->
				   	
				   </tr>		    		   
				</table>
			</odin:groupBox>
			</div>
        </td>
   </tr>

      
       
        <tr valign="top">
            <td>
               <div id="div_ab02"></div>
            </td>
        </tr>      
        <tr valign="top">
         <td>
			<odin:groupBox title="盘片导入(盘片格式<序号> <身份证>  <姓名> <户籍> <参保年月> <缴费基数> <用工性质><劳动合同开始时间><劳动合同结束时间><手机号码><学历>" >
				<table  border="0" id="yw2" align="center" width="100%"  cellpadding="0" cellspacing="0">
				   <tr>
				     <td><input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/></td>
				   </tr>			    		   
				</table>
			</odin:groupBox>
        </td>
       </tr>       
</table>



	<odin:toolBar property="myToolBar1">
						<odin:separator />
						<odin:fill></odin:fill>  
						<odin:separator />
						<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData2" isLast="true"></odin:buttonForToolBar> 
			</odin:toolBar>		
<odin:editgrid property="ac01" topBarId="myToolBar1"  title="参保人员列表(用工性质 2:城镇合同制职工 3:农村合同制工人 )" width="780" height="350" autoFill="false" >
<odin:gridJsonDataModel>
  <odin:gridDataCol name="check" />
  <odin:gridDataCol name="num" />
  <odin:gridDataCol name="eac001"/>
  <odin:gridDataCol name="aac003"/>
  <odin:gridDataCol name="aae135" />  
  <odin:gridDataCol name="aac013"/> 
  <odin:gridDataCol name="aic020"/>
  <odin:gridDataCol name="aac009"/>
   <odin:gridDataCol name="alerttime"/>
  <odin:gridDataCol name="eaa030"/>
  <odin:gridDataCol name="eaa031"/>
  <odin:gridDataCol name="eac101"/>
  <odin:gridDataCol name="aac011"/>
  <odin:gridDataCol name="error" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="selectall" gridName="ac01"  dataIndex="check" width="30" editor="checkbox" edited="true"/>
  <odin:gridColumn  id="yes" header="序号"  dataIndex="num" width="50"/>
  <odin:gridColumn  header="人员编码" dataIndex="eac001" width="80" edited="false" hidden="false"/>
  <odin:gridColumn  header="身份证号" dataIndex="aae135" width="120" edited="false" />
  <odin:gridColumn  header="姓名"  dataIndex="aac003" width="60" edited="false"/>
  <odin:gridColumn  header="户籍" dataIndex="aac009" width="50" editor="select" codeType="AAC009" edited="false"/> 
  <odin:gridColumn  header="参保年月" dataIndex="alerttime" width="80" edited="false"/>
  <odin:gridColumn  header="缴费基数" dataIndex="aic020" width="60" edited="false"/>
  <odin:gridColumn  header="用工性质" dataIndex="aac013" width="80" editor="select" codeType="AAC013" edited="false"/>
  <odin:gridColumn  header="合同开始时间" dataIndex="eaa030" width="60" edited="false"/>
  <odin:gridColumn  header="合同结束时间" dataIndex="eaa031" width="60" edited="false"/>
  <odin:gridColumn  header="手机号码" dataIndex="eac101" width="60" edited="false"/>
  <odin:gridColumn  header="学历" dataIndex="aac011" editor="select" codeType="AAC011" width="60" edited="false"/>
  <odin:gridColumn  header="错误信息" dataIndex="error" isLast="true" width="500" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]       
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:gridSelectColJs name="aab301" codeType="AAB301" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab009" codeType="EAB009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab030" codeType="EAB030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac009" codeType="AAC009" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac011" codeType="AAC011" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac086" codeType="EAC086" ></odin:gridSelectColJs>

<odin:editgrid property="ab02" applyTo="div_ab02" width="780" height="250" autoFill="false" beforeedit="filterAaz289">
<odin:gridJsonDataModel>
      <odin:gridDataCol name="check"/>
	  <odin:gridDataCol name="aae140"/>
	  <odin:gridDataCol name="aaz289"  /> 
	   <odin:gridDataCol name="aaa027"  /> 
	   <odin:gridDataCol name="ezd001" />
	   <odin:gridDataCol name="aae180_upper" /> 
	    <odin:gridDataCol name="aae180_lower" /> 
	   <odin:gridDataCol name="eac086" />
	  <odin:gridDataCol name="aab033"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
  	  <odin:gridColumn header="selectall" gridName="ab02"  width="50" dataIndex="check" editor="checkbox" edited="true" checkBoxClick="checkBoxClick" />
	  <odin:gridColumn  id="yes" header="险种类型" width="100" dataIndex="aae140" editor="select"  edited="false"/>
	  	   <odin:gridColumn   header="特殊标志" width="70" dataIndex="ezd001"  editor="select" codeType="EZD001" edited="false" hidden="false"/>
	  <odin:gridColumn  header="征缴费率" dataIndex="aaz289" codeType="AAZ289"  editorId="aaz289_filter" edited="false"  editor="select" width="260"/>
	  <odin:gridColumn   header="统筹区编码" width="70" dataIndex="aaa027" edited="false" hidden="true"/>
	   	  <odin:gridColumn   header="是否建账" width="70" dataIndex="eac086" editor="select" codeType="EAC086" edited="false" hidden="true"/>
	  	   <odin:gridColumn   header="缴费基数上限" width="120" dataIndex="aae180_upper"   edited="false"

  hidden="true"/>
 <odin:gridColumn   header="缴费基数下限" width="120" dataIndex="aae180_lower"  edited="false" 

  hidden="true"/>
	  <odin:gridColumn  header="征收方式" dataIndex="aab033" codeType="AAB033" edited="false" editor="select" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>

<odin:hidden property="assistanceflag" value="0"/>
</odin:form>
<script>
	Ext.onReady(function(){	
	document.getElementById("aaa").style.display="none";
	odin.setSelectValue("aac050",'01');
		filterAae160();
			time();
		
	});
</script>
</odin:base>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

