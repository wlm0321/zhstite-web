function clear(){
	odin.reset();
}
  
function query(){
    var mattercode=document.all.mattercode.value;
    var aae135=document.all.aae135.value; 
    var bjzt = document.all.bjzt.value;
    var aab301 = document.all.aab301.value;
    var eab009 = document.all.eab009.value;
    
    var sql = "Select Rownum Nump, t.*From (select * from (Select Nvl(d.Aab301, c.Areacode) Aab301, " +
    		" c.Aaz308, c.Projid, c.Mattercode, c.Gmtapply Aae036, c.Bjzt, " +
    		" d.Aac003, d.Aac002, e.Contacttelno,c.Gmtapply,c.Applyorigin ,(Select bab074 from task.zw_d01 Where projid = c.projid) bab074 " +
    		" From Zw_8043 c, Jy_Zw20 d, Applicantvo e,ac01 f Where c.Aaz308 = e.Aaz308 And d.aac002 = f.aae135(+) And d.aac003 = f.aac003(+) " +
    		" And c.Projid = d.Projid(+) And c.Affairtype <> '00' )  g where 1=1 ";
        if(mattercode!=""){
            sql+=" and g.mattercode = '" + mattercode + "'";
        }
        if(aae135!=""){
            sql+=" and g.aac002= '" + aae135 + "'";
        }
        if(bjzt!=null && bjzt!=""){
   	        sql+=" and g.Bjzt= '" + bjzt + "'";
        }
        if(aab301!=null && aab301 != ""){
        	sql+=" and g.aab301 = '"+aab301+"'"
        }
        if(eab009!=null && eab009 != ""){
        	sql+="And Exists (Select 1 From task.zw_d01 Where projid = g.projid And aaf013 ='"+eab009+"')";
        }
        
         sql+=" order by g.Gmtapply desc) t";
      odin.loadPageGridWithQueryParams("tasktable",{querySQL:sql,sqlType:"SQL"}); 
}

function tiaozhuan(nump){
	var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump-1); 
	if (aa ==null ){
	   return null;
	}else{
			if(aa.get("mattercode")=="确认-00253-001"||aa.get("mattercode")=="确认-00253-007"||aa.get("mattercode")=="确认-00253-002"
	||aa.get("mattercode")=="确认-00253-005"||aa.get("mattercode")=="确认-00253-004"){
		return "<input type='button' value='跳转' onclick='tz("+nump+")'/>"
	}else{
		return null;
	}
 }
} 
function tz(nump){
   var aa=odin.ext.getCmp('tasktable').store.data.itemAt(nump-1);  
   if(aa.get("bjzt")=="2"||aa.get("bjzt")=="9"){ 
   	   alert("该笔数据已办结或撤回无需跳转");
  	   return false;
   }
   
   if(aa.get("mattercode")=="确认-00253-001"){//出国带药
      getaac001(aa.get("aaz308"),aa.get("mattercode"),aa.get("projid"),cgdysuccfun,null,null,null);
   }else if (aa.get("mattercode")=="确认-00253-007"){//家庭病床
      getaac001(aa.get("aaz308"),aa.get("mattercode"),aa.get("projid"),jtbcsuccfun,null,null,null); 
   }else if (aa.get("mattercode")=="确认-00253-002"){//转外就医备案
      getaac001(aa.get("aaz308"),aa.get("mattercode"),aa.get("projid"),zwjysuccfun,null,null,null); 
   }else if (aa.get("mattercode")=="确认-00253-005"){//长住外地备案  
      getaac001(aa.get("aaz308"),aa.get("mattercode"),aa.get("projid"),czwdsuccfun,null,null,null); 
   }else if (aa.get("mattercode")=="确认-00253-004"){//规定病种备案 
      getaac001(aa.get("aaz308"),aa.get("mattercode"),aa.get("projid"),gdbzsuccfun,null,null,null); 
   } 
}  
//出国带药
function cgdysuccfun(response){
   var tabs=top.main.tabs;
   var aid="34f98fbc8b39eb4c617579dfd7ee422f"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("34f98fbc8b39eb4c617579dfd7ee422f","/pages/medicalmgmt/takemedicneabroadrecord/OpentakemedicneabroadrecordAction.do?aac001="+response.data.aac001+"&projid="+response.data.projid+"",true,"");
}
//家庭病床
function jtbcsuccfun(response){
   var tabs=top.main.tabs;
   var aid="17a64f522d41e705381a7bcfe52940d1"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("17a64f522d41e705381a7bcfe52940d1","/pages/medicalmgmt/familybedreg/OpenFamilyBedRegAction.do?aac001="+response.data.aac001+"&projid="+response.data.projid+"",true,"");
}
//转外就医备案
function zwjysuccfun(response){
   var tabs=top.main.tabs;
   var aid="7ef4120b7c8929c14173b567fdff4cc1"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("7ef4120b7c8929c14173b567fdff4cc1","/pages/medicalmgmt/egresshospitalcrossprovince/OpenEgressHospitalCrossProvinceAction.do?aac001="+response.data.aac001+"&projid="+response.data.projid+"",true,"");
}
//长住外地备案
function czwdsuccfun(response){
   var tabs=top.main.tabs;
   var aid="4028c72016cc598e0116cc758d0f0002"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("4028c72016cc598e0116cc758d0f0002","/pages/medicalmgmt/patientrelocatedreg/OpenPatientRelocatedRegAction.do?aac001="+response.data.aac001+"&projid="+response.data.projid+"",true,"");
} 
//规定病种备案 
function gdbzsuccfun(response){
   var tabs=top.main.tabs;
   var aid="4028c72016f541540116f66bf2c90005"; //模块编码，非子系统编码 	   
   var tab=tabs.getItem(aid);
   if (tab){tabs.remove(tab);}
   odin.loadPageInTab("4028c72016f541540116f66bf2c90005","/pages/medicalmgmt/especialdiseasereg/OpenEspecialDiseaseRegAction.do?aac001="+response.data.aac001+"&projid="+response.data.projid+"",true,"");
} 
function openToStop(feiyong,params,record,rowIndex){
		var row= rowIndex;
		var aaz308=record.data.aaz308;  
        return	"<a href='javascript:showDetail("+aaz308+")'>材料明细</a>";			
	}
function showDetail(aaz308){ 
	if(aaz308!=null&&aaz308!=""){
        var sql=" Select b.Attachpath From Zw_8043 a, Suffinfolist b Where a.Projid = b.Projid And a.Aaz308 = '"+aaz308+"'";
        var params = {};
        params.querySQL = sql;
        params.sqlType = "SQL";
        var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
        var data = odin.ext.decode(req.responseText).data.data; 
        if(data!=null&&data.length>0){
//        for(var i=0;i<data.length;i++){
//        var Attachpath = data[i].attachpath;
//    	window.showModalDialog(data[i].attachpath,null,"help:no;status:no;dialogWidth:60;dialogHeight:50");
//         } 
            window.showModalDialog(contextPath+"/pages/task/taskzw20/winopen.jsp?aaz308="+aaz308,null,"help:no;status:no;dialogWidth:65;dialogHeight:80");//help:no;status:no;dialogWidth:50;dialogHeight:18
        
        }else{
        	alert("该笔申报没有明细材料信息!"); 
        }
}
}


function compute(){}

function doDbClick(grid,rowIndex,event){
	document.all.aae013.value=""; 
	var aae013 = null
	var ds=grid.store.data;
	var mattercode = ds.itemAt(rowIndex).get("mattercode");
	var aaz308 = ds.itemAt(rowIndex).get("aaz308");
	var projid = ds.itemAt(rowIndex).get("projid");
	getcailiao(projid,cailiaosuccfun,null,null,null); 
}
function cailiaosuccfun(response){
	document.all.aae013.value = response.data;
}

function save(){
	var bjjg = document.all.bjjg.value;
	if (bjjg==null || bjjg == ""){
		alert("办结结果不能为空，请选择");
	  	return false;
	}
	
	var store = odin.ext.getCmp('tasktable').store;
	var saveData=new Array();
	var j=0;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    if(store.getAt(i).get('check')==true){
  	       saveData[j]={}; 
  	      for(k in store.data.itemAt(i).data){
				saveData[j][k]=store.data.itemAt(i).data[k];
			 }
		  j++;
  	       isCheck = true;
  	    }
  	}
  	var store1 = Ext.util.JSON.encode(saveData);//把数组打包成json
	document.all.grid1Data.value=store1;
  	
  	if(isCheck==false){
  	   alert("请选择数据");
  	   return false;
  	}else{
		odin.getGridJsonData("tasktable");
		document.all.flag.value="1";	
		odin.submit(document.all.taskzw20Form,savesuccess,null);
  	}
}

function savesuccess(response){
	alert("审核成功!"); 
	odin.reset();
}
function  recept(){
	var store = odin.ext.getCmp('tasktable').store;
	var saveData=new Array();
	var j=0;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    if(store.getAt(i).get('check')==true){
  	       saveData[j]={}; 
  	      for(k in store.data.itemAt(i).data){
				saveData[j][k]=store.data.itemAt(i).data[k];
			 }
		  j++;
  	       isCheck = true;
  	    }
  	}
  	var store1 = Ext.util.JSON.encode(saveData);//把数组打包成json
	document.all.grid1Data.value=store1;
  	
  	if(isCheck==false){
  	   alert("请选择数据");
  	   return false;
  	}else{
		odin.getGridJsonData("tasktable");
		document.all.flag.value="2";	
	 	odin.submit(document.all.TaskZw20Form,receptsuccess,null);
	  	}
}
function receptsuccess(response){
	alert("受理成功!"); 
	odin.reset();
}
function doPrint(){
		window.print();
	}	

var fileNameSim = "明细记录导出";
var sheetNameSim ="明细记录导出";
var querySQLSim = "";

function expMyExcelMX(){
	fileNameSim = "导出明细记录";
	sheetNameSim = "导出明细记录";
	
	var mattercode=document.all.mattercode.value;
    var aae135=document.all.aae135.value; 
    var bjzt = document.all.bjzt.value;
    var aab301 = document.all.aab301.value;
    var eab009 = document.all.eab009.value;
    
    var sql = "Select Rownum 序号,f_getaa10('AAB301',t.Aab301) 统筹区,f_getaa10('APPLYORIGIN',t.Applyorigin) 申报来源,t.Projid 统一办件编码,"+
              " f_getaa10('MATTERCODE',t.Mattercode) 事项名称,t.Gmtapply 办结申请日期,t.Aac003 姓名,t.Aac002 身份证号码,"+
              " t.Contacttelno 联系方式,t.Bab074 镇街道,decode(t.bjzt,'0','未受理','1','已受理','2','已办结','9','撤回') 办件状态  "+
              " From (select * from (Select Nvl(d.Aab301, c.Areacode) Aab301, " +
    		  " c.Aaz308, c.Projid, c.Mattercode, c.Gmtapply Aae036, c.Bjzt, " +
    		  " d.Aac003, d.Aac002, e.Contacttelno,c.Gmtapply,c.Applyorigin ,(Select bab074 from task.zw_d01 Where projid = c.projid) bab074 " +
    		  " From Zw_8043 c, Jy_Zw20 d, Applicantvo e,ac01 f Where c.Aaz308 = e.Aaz308 And d.aac002 = f.aae135(+) And d.aac003 = f.aac003(+) " +
    		  " And c.Projid = d.Projid(+) And c.Affairtype <> '00' )  g where 1=1 ";
        if(mattercode!=""){
            sql+=" and g.mattercode = '" + mattercode + "'";
        }
        if(aae135!=""){
            sql+=" and g.aac002= '" + aae135 + "'";
        }
        if(bjzt!=null && bjzt!=""){
   	        sql+=" and g.Bjzt= '" + bjzt + "'";
        }
        if(aab301!=null && aab301 != ""){
        	sql+=" and g.aab301 = '"+aab301+"'"
        }
        if(eab009!=null && eab009 != ""){
        	sql+="And Exists (Select 1 From task.zw_d01 Where projid = g.projid And aaf013 ='"+eab009+"')";
        }
        
         sql+=" order by g.Gmtapply desc) t";
	
	
    querySQLSim = sql; 
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}

