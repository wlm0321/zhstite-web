<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>月结算审核</title>
<odin:head />
</head>

<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="<%=request.getContextPath()%>/js/UtilJs.js"></script>
<script type="text/javascript" src="AllocateMonthlyDrgsReverify.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script>
	function doSave(){
		alert('按钮单击事件触发！');     
	}
</script>

<odin:toolBar property="floatToolBar"  applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="审核通过(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:fill/>
	<odin:buttonForToolBar text="批量审核通过(<U>S</U>)" handler="savetoall" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar text="审核不通过(<U>U</U>)" handler="saveNoPass" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" align="center">
<tr>
  <td>
<odin:groupBox title="查询条件">
	<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>
	   		<td colspan="2">       
	    	<table>
	    	<tr>
	       		<odin:dateEdit property="aae0301" label="月结算经办日期" size="20"  onkeydown="doTab(this)" onblur="doTime(this)" />
	     		<odin:dateEdit property="aae0311" label="-" size="20" onkeydown="doTab(this)" onblur="doAae031(this)" />		
			</tr>
			</table>
			<td>   		
		 	<odin:select property="aae0441" hideTrigger="true" displayField="value"  minChars="2" onchange="getInfo"  onblur="oncle(this)"
		     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" 
		     	tpl="odin.showSelCodeFtl" size="35" label="定点机构">		   
  		 	</odin:select>	
  		 	<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>	
   		 	<odin:hidden property="aaz1071" />
		 	<odin:hidden property="akc2641" />
	   </tr>
	   <tr>	
	   		<td colspan="2">       
	    	<table>
	    	<tr>
				<odin:select property="aka0181" codeType="EKZ025Y" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;复审状态"  
					editor="false" filter="aaa102 in ('4','5')" value="4"  size="15"/> 
				<odin:select property="ekf004" codeType="ekf004" label="&nbsp;&nbsp;&nbsp;&nbsp;管理员" disabled="false" size="15" ></odin:select>  
			</tr>
			</table>
			<td> 	
       </tr>
       <tr>
			<td colspan="2" >
				<table id="div1"  >	
				<tr>	
		  		<odin:select property="eae0201" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;险种类型" 
		  			data="['20','职工医保'],['27','老办法'],['25','居民医保'],['100','全部']" value="20" 
		  			 editor="false" size="15"/>
		  		<odin:select property="akb0221" codeType="AKB022" label="&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;结算类型" 
		  			filter="aaa102 in('1','4','5','6')" onchange="selectakb022()" editor="false" size="15"/>
		  		</tr>
				</table> 
			</td>					
		 	<td colspan="2" align="right"><odin:button text="查询(<U>Q</U>)" handler ="onQuery" /></td>
	   </tr>
	</table>
</odin:groupBox>  
<odin:hidden property="aka0281" value="0" />
<odin:hidden property="aae016" />
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/allocatemonthlydrgsreverify/SaveAction.do?method=save" method="post">
 <odin:hidden property="grid1Data" />
<odin:gridSelectColJs name="aka028" codeType="aka028"></odin:gridSelectColJs>	
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka018" codeType="aka018"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae0201"/>

<odin:grid property="grid1" autoFill="false" title="月结算信息" width="768" height="200" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check"/>  
  	<odin:gridDataCol name="aka018" />
  	<odin:gridDataCol name="aka028" />
  	<odin:gridDataCol name="aae044" />
  	<odin:gridDataCol name="aae008" />
  	<odin:gridDataCol name="aae009" />
  	<odin:gridDataCol name="aae010" />
  	<odin:gridDataCol name="eaz002" />
  	<odin:gridDataCol name="aae016" />
   	<odin:gridDataCol name="ake056" /> 
  	<odin:gridDataCol name="aae030" />
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="akb065" type="float"/>
  	<odin:gridDataCol name="ekb009" type="float"/>
  	<odin:gridDataCol name="akb079" type="float"/>
  	<odin:gridDataCol name="ekb014" type="float"/>
  	<odin:gridDataCol name="ekb015" type="float"/>
  	<odin:gridDataCol name="ake046" type="float"/>
  	<odin:gridDataCol name="akb068" type="float"/>
  	<odin:gridDataCol name="ekb001" type="float"/>
  	<odin:gridDataCol name="ekb002" type="float"/>
  	<odin:gridDataCol name="ekb005" type="float"/> 
  	<odin:gridDataCol name="ekb003" type="float"/>
  	<odin:gridDataCol name="ekb017" type="float"/> 
  	<odin:gridDataCol name="ekb004" type="float"/>
  	<odin:gridDataCol name="akb094" type="float"/>
  	<odin:gridDataCol name="akb082" type="float"/>
  	<odin:gridDataCol name="akb090" type="float"/>
  	<odin:gridDataCol name="akb069" type="float"/>
  	<odin:gridDataCol name="ekb020" type="float"/>
    <odin:gridDataCol name="ekb021" type="float"/>
    <odin:gridDataCol name="ekb022" type="float"/>
    <odin:gridDataCol name="ekb023" type="float"/>
    <odin:gridDataCol name="ekb024" type="float"/>
    <odin:gridDataCol name="ekb025" type="float"/>
    <odin:gridDataCol name="ekb026" type="float"/>
    <odin:gridDataCol name="ekb027" type="float"/>
    <odin:gridDataCol name="ekb028" type="float"/>
    <odin:gridDataCol name="ekb029" type="float"/>
    
    <odin:gridDataCol name="ekb016"  type="float"/>
    <odin:gridDataCol name="ekb034"  type="float"/>
    <odin:gridDataCol name="ekb036"  type="float"/>
    <odin:gridDataCol name="ekb001"  type="float"/>
    <odin:gridDataCol name="ekb001a"  type="float"/>
    <odin:gridDataCol name="ekb001b"  type="float"/>
    <odin:gridDataCol name="eae020" />
    <odin:gridDataCol name="akb070"  type="float"/>
    <odin:gridDataCol name="akb071"  type="float"/>
    
    <odin:gridDataCol name="ekb102" type="float"/>
  	<odin:gridDataCol name="ekb103" type="float"/> 
  	<odin:gridDataCol name="ekb104" type="float"/> 
  	<odin:gridDataCol name="ekb105" type="float"/>
  	<odin:gridDataCol name="ekb106" type="float"/>
  	<odin:gridDataCol name="ekb107" type="float"/>
  	<odin:gridDataCol name="ekb108" type="float"/>
  	<odin:gridDataCol name="ekb038" type="float"/>
  	<odin:gridDataCol name="ekb039" type="float"/>
  	<odin:gridDataCol name="akc264" type="float" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"/>
	<odin:gridColumn  header="复审状态" dataIndex="aae016"  codeType="aae016"  editor="select"  width="70"/>
	<odin:gridColumn  header="结算状态" dataIndex="aka018" codeType="aka018" editor="select" edited="false"  width="60"/>
	<odin:gridColumn  header="结算类型" dataIndex="aka028" codeType="aka078" editor="select" edited="false"  width="60"/>
	
	<odin:gridColumn  header="险种类型" width="80" dataIndex="eae020" codeType="EAZ0201" editor="select"/>
	
	<odin:gridColumn  header="定点机构" dataIndex="aae044" width="80"/>
	<odin:gridColumn  header="银行名称" dataIndex="aae008" width="80"/>
  	<odin:gridColumn  header="银行户名" dataIndex="aae009" width="80"/>
  	<odin:gridColumn  header="银行账号" dataIndex="aae010" width="80"/>
    <odin:gridColumn  header=" " dataIndex="eaz002" hidden="true" width="70"/>
	<odin:gridColumn  header="月结算经办时间" dataIndex="ake056" width="90"/>
    <odin:gridColumn  header="登帐开始日期" dataIndex="aae030" width="80"/>
    <odin:gridColumn  header="登帐结束日期" dataIndex="aae031" width="80"/>
    <odin:gridColumn  header="总费用" dataIndex="akb065" width="80"/>
    <odin:gridColumn  header="门诊次数" dataIndex="ekb009" width="80"/>
    <odin:gridColumn  header="住院次数" dataIndex="akb079" width="80"/>  
    <odin:gridColumn  header="当年账户" dataIndex="ekb014" width="80"/>
    <odin:gridColumn  header="历年账户" dataIndex="ekb015" width="80"/>
    <odin:gridColumn  header="共济账户" dataIndex="ake046" width="80"/>
    <odin:gridColumn  header="统筹基金" dataIndex="akb068" width="60"/>
    <odin:gridColumn  header="公务员补助" dataIndex="ekb002" width="80"/> 
    <odin:gridColumn  header="单位补助" dataIndex="ekb005" width="80"/>
	<odin:gridColumn  header="二乙基金" dataIndex="ekb017" width="80"/>
    <odin:gridColumn  header="劳模基金" dataIndex="ekb004" width="80"/>
    <odin:gridColumn  header="离休基金" dataIndex="ekb003" width="80"/>
    
     <odin:gridColumn  header="残保基金" width="80" dataIndex="ekb036" />
	<odin:gridColumn  header="优抚基金" width="80" dataIndex="ekb034" />
	<odin:gridColumn  header="民政救助" width="80" dataIndex="ekb016" />
<!--		注：ekb001 当险种是职工医保或者老办法时 ekb001叫做补充保险 当险种是居民医保时 ekb001叫做大病保险-->
	<odin:gridColumn  header="补充保险" width="80" dataIndex="ekb001" />
	<odin:gridColumn  header="大病保险" width="80" dataIndex="ekb001a" />
    
    <odin:gridColumn  header="社保支付" dataIndex="akb094" width="80"/>
    <odin:gridColumn  header="补充大病" dataIndex="ekb001b" width="100"/>
	<odin:gridColumn  header="审核扣款(明细)" dataIndex="akb069" editor="text" width="100"  />
	<odin:gridColumn  header="审核扣款" dataIndex="ekb020" editor="number" width="100"  />
	<odin:gridColumn  header="扣除定金" dataIndex="ekb028" editor="number" width="100"  />
    <odin:gridColumn  header="暂缓拨付" dataIndex="ekb011" width="80"/>
    <odin:gridColumn  header="支付暂缓拨付款" dataIndex="ekb029" editor="number" width="100"  />
    <odin:gridColumn  header="调整金额" dataIndex="ekb027" width="80"/>
    <odin:gridColumn  header="预留比例" dataIndex="akb082" width="80"/>
    <odin:gridColumn  header="预留金额" dataIndex="akb090" width="80"/>
    <odin:gridColumn  header="诚信金扣款" dataIndex="akb070" width="100"/>
    <odin:gridColumn  header="阳光医保审核扣款" dataIndex="akb071" width="100"/>
    <odin:gridColumn  header="DRGS中住院按项目支付额" dataIndex="ekb102" width="80" hidden="true"/>
    <odin:gridColumn  header="DRGS支付额" dataIndex="ekb103" width="80"/> 
    <odin:gridColumn  header="本地率追加金额" dataIndex="ekb104" width="80"/> 
    <odin:gridColumn  header="异地追加金额" dataIndex="ekb105" width="80"/> 
    <odin:gridColumn  header="住院未列入DSGS统筹" dataIndex="ekb106" width="120"/>
    <odin:gridColumn  header="住院未列入DSGS基金支出（其他基金）" dataIndex="ekb107" width="80" hidden="true"/>
    <odin:gridColumn  header="异地调整金额" dataIndex="ekb108" width="80"/>
    <odin:gridColumn  header="工会互助" width="80" dataIndex="ekb038" />
    <odin:gridColumn  header="大病无忧" dataIndex="ekb039" width="80"/>
	<odin:gridColumn  header="社保实付总额" dataIndex="akc264" width="80" isLast="true" />
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:grid>
<odin:groupBox title="拨付详细信息">
	<table border="0" id="myform1" align="center" width="100%" cellpadding="0" cellspacing="0">
	    <tr>
			<odin:textEdit property="aae044_1" label="定点机构"  readonly="true" size="50" colspan="4" />
	     	<odin:textEdit property="aae030_1" label="开始时间"  readonly="true" size="11"/>
	     	<odin:textEdit property="aae031_1" label="结束时间"  readonly="true" size="11"/>
	   	</tr>
	   	<tr>
	   	   <odin:textEdit property="ekb009" label="门诊次数"  readonly="true" size="11"/>
	       <odin:textEdit property="akb079"   label="住院次数"  readonly="true" size="11"/>
	       <odin:textEdit property="ekb021"   label="规定病次数"  readonly="true" size="11"/>
	       <odin:textEdit property="ekb022"   label="家庭病床次数"  readonly="true" size="11"/> 
	   	</tr>
	   	<tr> 
         	<odin:textEdit property="akb065"   label="总费用"    readonly="true" size="11"/>
         	<odin:textEdit property="ekb014" label="当年账户"  readonly="true" size="11"/>
	     	<odin:textEdit property="ekb015" label="历年账户"  readonly="true" size="11"/>
	     	<odin:textEdit property="ake046" label="共济账户"  readonly="true" size="11"/>
	   	</tr>
	   <tr>
	     	<odin:textEdit property="akb068" label="非住院统筹基金"  readonly="true" size="11"/> 
	     	<odin:textEdit property="ekb106" label="住院统筹基金"  readonly="true" size="11"/> 
	     	<odin:textEdit property="ekb103" label="DRGS金额"  readonly="true" size="11"/> 
	     	<odin:textEdit property="ekb104" label="本地追加金额"  readonly="true" size="11"/>
	   	</tr>
	   	<tr>
	   	    <odin:textEdit property="ekb105" label="异地追加金额"  readonly="true" size="11"/>
	   	    <odin:textEdit property="ekb002" label="公务员补助" readonly="true" size="11"/> 
	   	    <odin:textEdit property="ekb005" label="单位补助"  readonly="true" size="11"/>
	     	<odin:textEdit property="ekb017" label="二乙基金"  readonly="true" size="11"/> 
	   	</tr>
	   	 <tr>
	   	    <odin:textEdit property="ekb004" label="劳模基金"  readonly="true" size="11"/> 
	   	    <odin:textEdit property="ekb003" label="离休基金"  readonly="true" size="11"/> 
	   	    <odin:textEdit property="ekb036" label="残保基金" readonly="true" size="11"/>
	     	<odin:textEdit property="ekb034" label="优抚基金" readonly="true" size="11"/>
			
		</tr>
	   	<tr>
	   	    <odin:textEdit property="ekb016" label="民政救助" readonly="true" size="11"/>
	   	    <odin:textEdit property="ekb001" label="补充保险" readonly="true" size="11"/>  
	   	    <odin:textEdit property="ekb001a" label="大病保险" readonly="true" size="11"/> 
	   	    <odin:textEdit property="ekb108" label="异地调整金额"  readonly="true" size="11"/> 
	   	    
	    </tr>
	    <tr> 
	        <odin:textEdit property="akb094" label="社保支付"  readonly="true" size="11"/>  
	     	<odin:textEdit property="ekb001b" label="补充大病" readonly="true" size="11"/> 
	   	 	<odin:textEdit property="akb069" label="审核扣款(明细)" readonly="true" size="11"/>
	   	 	<odin:numberEdit property="akb070" label="诚信金扣款"  decimalPrecision="2" readonly="true"  style="color:#FF0000;"  onchange="akb070Change(this)" size="11"/>
	    	
	   	 </tr>
	   	 <tr>
	   	    <odin:numberEdit property="akb071" label="阳光医保审核扣款"  decimalPrecision="2" readonly="true"  style="color:#FF0000;"  onchange="akb071Change(this)" size="11"/>
	   	 	<odin:numberEdit property="ekb020" label="审核扣款"  decimalPrecision="2"  readonly="true"  style="color:#FF0000;"  onchange="ekb020Change(this)" size="11"/>
	      	<odin:numberEdit property="ekb028" label="扣除定金"  decimalPrecision="2"  readonly="true"  style="color:#FF0000;"  onchange="ekb028Change(this)" size="11"/>
            <odin:numberEdit property="ekb011" label="暂缓拨付" style="color:#FF0000;" readonly="true" decimalPrecision="2"  onchange="ekb011Change(this)" size="11"/>
	      	 </tr> 
        <tr> 
            <odin:numberEdit property="ekb029" label="支付暂缓拨付款"   style="color:#FF0000;" readonly="true" decimalPrecision="2"  onchange="ekb029Change(this)" size="11"/>
            <odin:numberEdit property="ekb027" label="调整金额"   style="color:#FF0000;" readonly="true"  decimalPrecision="2"  onchange="ekb027Change()" size="11"/>
            <odin:textEdit property="akb082" label="预留比例"  readonly="true" size="11"/>
	    	<odin:textEdit property="akb090" label="预留金额"  readonly="true" size="11"/>
		</tr>
	     <tr>  
	    	<odin:textEdit property="akc264" label="社保实付总额"     readonly="true" size="11"/>
	    	<odin:textEdit property="ekb038" label="工会互助" readonly="true" size="11"/>
	    	<odin:textEdit property="ekb039" label="大病无忧" readonly="true" size="11"/>
		</tr>
	  <tr> 
      	 <odin:textEdit property="aae013"  label="备注"  size="88" colspan="8" ></odin:textEdit>
	  	 <odin:hidden property="aae016" />
	     <odin:hidden property="aaz107" />
	     <odin:hidden property="aaz272" />
	     <odin:hidden property="eka024" />
	     <odin:hidden property="eaz002" />
	     <odin:hidden property="flag"/>
	   </tr>
	 </table> 
</odin:groupBox>
</odin:form>
</td>
</tr>
</table>
</odin:base>
<script>
Ext.onReady(function(){	
	var date=SysParam.sysdate;
	var date=SysParam.sysdate;
	document.all.aae0311.value=date.format('Y-m-d');
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+(mm)+"-01";		
			
	document.all.aae0301.value=sysdate;	
		 
	var filter='';
	if(MDParam.param1=='56'){
		document.getElementById("div1").style.display = "block";
		//document.getElementById("div2").style.display = "block";
		filter = "aaa102 in('5','6')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','5');
	} else if(MDParam.param1=='4'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		odin.setSelectValue('eae0201','20');
	} else if(MDParam.param1=='44'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		odin.setSelectValue('eae0201','20');
	} else if(MDParam.param1=='441'){
		filter = "aaa102 in('4')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','4');
		odin.setSelectValue('eae0201','20');
	}
	else{
		filter = "aaa102 in ('1')";
   		odin.loadDataForSelectStore('akb0221','AKB022',null,filter,true);
		odin.setSelectValue('akb0221','1');
		odin.setSelectValue('eae0201',MDParam.param1);
	}
});
		
function oncle(obj){
	if(obj.value==""){
		document.all.aaz1071.value=""; 
	}
}
</script>
</body>
</html>
<tags:SysParam/>

