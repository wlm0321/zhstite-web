   var flag = false;
   var erorList = new Array();
   var clickcount=0;


   function clear(){ 
     odin.reset();
	}
	

   function beforeTabChange(tabPanel,newTab,currentTab){
       if(newTab.getId()=="tab2"){//错误明细
         if(flag){
        	var medcalinfo = Ext.getCmp("list1").store;
	 		medcalinfo.removeAll();
  			medcalinfo.add(erorList);	
    		}	
        }
	}
	
	function excuteExcel(){
	 var gridData=readExcel("22");
	 var listData=new Array();
	 if(gridData!=null){
	     for(var i=1;i<gridData.length;i++){
		     listData[i]={};
	         listData[i].check=true;
	         listData[i].gam022=gridData[i][0];//数据来源
	         listData[i].gam001=gridData[i][1];//药品代码
	         listData[i].gam002=gridData[i][2];//注册名称
	         listData[i].gam003=gridData[i][3];//商品名称
	         listData[i].gam004=gridData[i][4];//注册剂型
	         listData[i].gam005=gridData[i][5];//实际剂型
	         listData[i].gam006=gridData[i][6];//注册规格
	         listData[i].gam007=gridData[i][7];//实际规格
	         listData[i].gam008=gridData[i][8];//包装材质
	         listData[i].gam009=gridData[i][9];//最小包装数量
	         listData[i].gam010=gridData[i][10];//最小制剂单位
	         listData[i].gam011=gridData[i][11];//最小包装单位
	         listData[i].gam012=gridData[i][12];//药品企业
	         listData[i].gam013=gridData[i][13];//批准文号
	         listData[i].gam014=gridData[i][14];//药品本位码
	         listData[i].gam015=gridData[i][15];//市场状态
	         listData[i].gam016=gridData[i][16];//分包装企业
	         listData[i].gam017=gridData[i][17];//医保药品名称
	         listData[i].gam018=gridData[i][18];//2020版甲乙类
	         listData[i].gam019=gridData[i][19];//医保剂型
	         listData[i].gam020=gridData[i][20];//编号
	         listData[i].gam021=gridData[i][21];//备注
        
	     }
	     var checkData=Ext.util.JSON.encode(listData);
	     check(checkData,checkInfoSuccess,null);
	    }else{
	      Ext.getCmp("panel0").collapse(true);
	 }
}



   function checkInfoSuccess(response){
     var listStore =Ext.getCmp("list").store;
     var list1Store=Ext.getCmp("list1").store;
     var rs = new Array();
     var rs1 = new Array();
     var j=0;
     var k=0;
     for(var i=0;i<response.data.length;i++){
        if(response.data[i].check){
  		rs[j]= new Ext.data.Record(response.data[i]);
  		j++;
  		}else{
  		rs1[k] = new Ext.data.Record(response.data[i]);
  		k++;
  	  } 
     }   
     
      listStore.removeAll;
  	  listStore.add(rs);
  	  
      errorList=rs1;
      flag=true;
      
      list1Store.removeAll();
  	  list1Store.add(rs1);
  	  
  	  Ext.getCmp("panel0").collapse(true);
  	  
  	  odin.alert("导入成功："+j+"条;错误："+k+"条");
    
    }
    
 
    
    function expExcelData(){
      expExcle("list1");
    }
    
    function save(){
     if(clickcount>0){
      alert('该数据已保存');
      return false;  
     }
     var gridItemStore =Ext.getCmp("list").store;
     if(gridItemStore.data.length==0){
      alert('没有录入的人，请不要点击保存');
      return false; 
     }
     var saveData=new Array();
     var j=0;
     for(var i=0;i<gridItemStore.data.length;i++){
       if(gridItemStore.data.itemAt(i).get('check')==true){
         saveData[j]={};
         for(k in gridItemStore.data.itemAt(i).data){
          saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
         }
         j++;
       }
    
     }
     var store=Ext.util.JSON.encode(saveData);
     document.all.grid1Data.value=store;
     
     odin.submit(document.all.NationalDrugsImportForm,saveSuccess,null);
     
     clickcount++;
    }
    
    function saveSuccess(response){
	 alert("保存成功！");
	 odin.reset();
	}
	
	
	

