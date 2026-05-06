<%@ page language="java" contentType="text/html; charset=GBK" %>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ page import="com.insigma.siis.local.business.queuemgmt.bs.*,java.util.*"%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
<title></title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<script type="text/javascript" src="OperationRealtimeScout.js"></script>
<script type="text/javascript" src="getCollectivityOperationInfoStub.js"></script>
<script type="text/javascript" src="changeOperationInfoStub.js"></script>
<script type="text/javascript" src="getJklxStub.js"></script>
<body>

<odin:base>
<table align="center">
    <odin:select property="jklx" width="180" data="['1','业务大厅总体业务情况监控'],['2','业务队列的实时监控'],
    ['3','各柜台业务情况监控']" value='1' label="监控类型" onchange="changeJklx" /> 
</table> 

<div id="waitque">
<br>
<br>
<br>
<br>
<br>
<table width="100%" border="0" bgcolor="#99CCFF">
  <tr bgcolor="#ffffff">
    <td colspan="2">
      <table width="100%" >
         <tr height="40">
           <td width="20%"><font size="2">领号总人数:<label id="lhzrs" ></label> 位</font></td>
           <td width="20%"><font size="2">已经服务人数:<label id="yjfwrs" ></label> 位</font></td>
           <td width="20%"><font size="2">正在等候人数:<label id="zzdhrs" ></label> 位</font></td>
           <td width="20%"><font size="2">等候最少时间:<label id="dhzssj" ></label> 分钟</font></td>
           <td width="20%"><font size="2">等候最长时间:<label id="dhzcsj" ></label> 分钟</font></td>
         </tr>
      </table>
    </td>
  </tr>
  <tr bgcolor="#ffffff" height="40">
    <td width="19%"><font size="2">大厅已经服务人数<br>(<label id="yjfwrs2" ></label>/<label id="lhzrs2" ></label>)比例=<label id="yjfwrsbl" ></label></font></td>
    <td width="81%"><img src="../img/11.bmp" id="img1" height="20" width="1%"/></td>
  </tr>
  <tr bgcolor="#ffffff" height="40">
    <td><font size="2">大厅正在等候顾客人数<br>(<label id="zzdhrs2" ></label>/<label id="lhzrs3" ></label>)&nbsp;比例=<label id="zzdhrsbl" ></label></font></td>
    <td><img src="../img/11.bmp" id="img2" height="20" width="1%"/></td>
  </tr>
  <tr bgcolor="#ffffff" height="40">
    <td><font size="2">大厅顾客平均等候时长<br>&nbsp;<label id="pjdhsj" ></label>分钟&nbsp;比例=<label id="pjdhsjbl" ></label></font></td>
    <td><img src="../img/22.bmp" id="img3" height="20" width="1%"/></td>
  </tr>
</table>

<br>
<br>
<br>
<table align="center">
  <tr>
    <td>
       <font size="2">倒计时：</font><span id="show" style="font-size : 20px; color : red;">20</span>
    </td>
  </tr>
</table>
</div>

<div id="groupset" style="display='none';">
<br>
<br>
<br>
<table width="100%" border="0" bgcolor="#99CCFF">
  <tr bgcolor="#ffffff" height="20">
    <td align="center" width="28%"><font size="2">业务队列</font></td>
    <td align="center" width="24%"><font size="2">队列已经服务笔数</font></td>
    <td align="center" width="24%"><font size="2">队列现在等候顾客数量</font></td>
    <td align="center" width="24%"><font size="2">队列顾客平均等候时间</font></td>
  </tr>
<%   
      OperationRealtimeScoutBS find=new OperationRealtimeScoutBS();
      List<OperationRealtimeScoutDTO> dtoLst =find.getGroupRealtimeScoutInto("0");
      for (int i=0;i<dtoLst.size();i++){
    	  OperationRealtimeScoutDTO dto=(OperationRealtimeScoutDTO)dtoLst.get(i);   

%>
 <% if (i==dtoLst.size()-1){ %>
  <tr bgcolor="#ffffff" height="20">
   <td><font size="2" color="red">社保队列合计：</font></td>
   <td align="center"><font size="2" color="red"><%=dto.getDlyjfwzbs()%>&nbsp;位</font></td>
   <td align="center"><font size="2" color="red"><%=dto.getDlxzdhgkzrs()%>&nbsp;位</font></td>
   <td align="center"><font size="2" color="red"><%=dto.getDldhzsj()%>&nbsp;分钟</font></td>
  </tr>
 <%}else{%> 
  <tr bgcolor="#ffffff" height="20">
    <td><font size="2"><%=dto.getGroupname()%></font></td>
    <td align="center"><font size="2"><%=dto.getDlyjfwbs()%>&nbsp;位</font></td>
    <td align="center"><font size="2"><%=dto.getDlxzdhgksl()%>&nbsp;位</font></td>
    <td align="center"><font size="2"><%=dto.getDlgkpjdhsj()%>&nbsp;分钟</font></td>
  </tr> 
 <%}%> 
<%}%> 
<%   
      dtoLst =find.getGroupRealtimeScoutInto("1");
      for (int i=0;i<dtoLst.size();i++){
    	  OperationRealtimeScoutDTO dto2=(OperationRealtimeScoutDTO)dtoLst.get(i);   

%>
 <% if (i==dtoLst.size()-1){ %>
  <tr bgcolor="#ffffff" height="20">
   <td><font size="2" color="red">医保队列合计：</font></td>
   <td align="center"><font size="2" color="red"><%=dto2.getDlyjfwzbs()%>&nbsp;位</font></td>
   <td align="center"><font size="2" color="red"><%=dto2.getDlxzdhgkzrs()%>&nbsp;位</font></td>
   <td align="center"><font size="2" color="red"><%=dto2.getDldhzsj()%>&nbsp;分钟</font></td>
  </tr>
 <%}else{%> 
  <tr bgcolor="#ffffff" height="20">
    <td><font size="2"><%=dto2.getGroupname()%></font></td>
    <td align="center"><font size="2"><%=dto2.getDlyjfwbs()%>&nbsp;位</font></td>
    <td align="center"><font size="2"><%=dto2.getDlxzdhgksl()%>&nbsp;位</font></td>
    <td align="center"><font size="2"><%=dto2.getDlgkpjdhsj()%>&nbsp;分钟</font></td>
  </tr> 
 <%}%> 
<%}%> 
</table>
<br>
<table align="center">
  <tr>
    <td>
       <font size="2">倒计时：</font><span id="show2" style="font-size : 20px; color : red;">20</span>
    </td>
  </tr>
</table>
</div>

<div id="userset" style="display='none';">
<table width="100%" border="0" bgcolor="#99CCFF">
  <tr bgcolor="#ffffff" height="20">
    <td align="center" width="18%"><font size="2">柜台号</font></td>
    <td align="center" width="18%"><font size="2">服务状态</font></td>
    <td align="center" width="28%"><font size="2">当前业务</font></td>
    <td align="center" width="18%"><font size="2">当前号码</font></td>
    <td align="center" width="18%"><font size="2">已办理笔数</font></td>
  </tr>
 <%   
      List<OperationRealtimeScoutDTO> dtoLst2 =find.getUserRealtimeScoutInto();
      for (int i=0;i<dtoLst2.size();i++){
    	  OperationRealtimeScoutDTO dto=(OperationRealtimeScoutDTO)dtoLst2.get(i);   

%>
  <tr bgcolor="#ffffff" height="20">
     <td align="center"><font size="2"><%=dto.getUserid()%></font></td>
     <td align="center"><font size="2"><%=dto.getStatus()%></font></td>
     <td align="center"><font size="2"><%=dto.getGroupname()%></font></td>
     <td align="center"><font size="2"><%=dto.getQno()%></font></td>
     <td align="center"><font size="2"><%=dto.getCzyyjfwbs()%></font></td>
  </tr> 
<%}%> 
</table>
<br>
<table align="center">
  <tr>
    <td>
       <font size="2">倒计时：</font><span id="show3" style="font-size : 20px; color : red;">20</span>
    </td>
  </tr>
</table>
</div>
</odin:base>
<script>
	Ext.onReady(function(){
	    getJklx(getJklxSuccess,failfun,true,true);
	});
	function getJklxSuccess(response){
	    odin.setSelectValue('jklx',response.data);
	    changeJklx();
	}
</script>
</body>
</html>

